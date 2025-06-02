package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.AdminViewModel;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final AdminService adminService;
    private final WorkshopOwnerService workshopOwnerService;
    private final WorkshopService workshopService;
    private final EBikeService ebikeService;
    private final TestBenchService testBenchService;
    private final TechnicianService technicianService;
    private final CustomerService customerService;
    private final TestReportService testReportService;
    private final TestService testService;
    private final TestErrorService testErrorService;
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(AdminController.class);
    private final UserService userService;


    public AdminController(AdminService adminService, WorkshopOwnerService workshopOwnerService, WorkshopService workshopService, EBikeService ebikeService, TestBenchService testBenchService, TechnicianService technicianService, CustomerService customerService, TestReportService testReportService, TestService testService, TestErrorService testErrorService, UserService userService) {
        this.adminService = adminService;
        this.workshopService = workshopService;
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.testBenchService = testBenchService;
        this.technicianService = technicianService;
        this.customerService = customerService;
        this.testReportService = testReportService;
        this.testService = testService;
        this.testErrorService = testErrorService;
        this.userService = userService;
    }

    @GetMapping
    public String getDashboard(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();


        List<TestError> testErrors = testErrorService.getRecentErrors(5);
        Map<Long, String> testBenchLabels = new HashMap<>();

        for (TestError error : testErrors) {
            Test test = error.getTest();
            TestBench bench = test.getTestBench();
            if (bench != null && bench.getWorkshop() != null) {
                String label = bench.getWorkshop().getName() + " " + bench.getSerialNumber();
                testBenchLabels.put(test.getTestID(), label);
            }
        }

        Map<String, Long> uptimeStats = new HashMap<>();
        for (BenchStatus status : BenchStatus.values()) {
            uptimeStats.put(status.name(), (long) testBenchService.getBenchesByStatus(status).size());
        }
        try {
            model.addAttribute("uptimeStatsJson", new ObjectMapper().writeValueAsString(uptimeStats));
        } catch (JsonProcessingException e) {
            logger.error("Failed to serialize uptimeStats", e);
            model.addAttribute("uptimeStatsJson", "{}");
        }

        long currentMonthBikes = testReportService.countProcessedBikesThisMonth();
        long lastMonthBikes = testReportService.countProcessedBikesLastMonth();
        long thisMonthUse = testReportService.countReportsThisMonth();
        long lastMonthUse = testReportService.countReportsLastMonth();

        double percentage = testReportService.calculateBikeGrowthPercentage(currentMonthBikes, lastMonthBikes);
        double usagePercentage = testReportService.calculateUsageGrowthPercentage(thisMonthUse, lastMonthUse);


        long errorsThisMonth = testErrorService.countErrorsThisMonth();
        long errorsLastMonth = testErrorService.countErrorsLastMonth();
        double errorGrowth = testErrorService.calculateErrorGrowth(errorsThisMonth, errorsLastMonth);

        List<Technician> pendingTechnicians = technicianService.getPendingTechnicians();
        List<WorkShopOwner> pendingWorkshopOwners = workshopOwnerService.getPendingWorkshopOwners();

        model.addAttribute("thisMonthUse", thisMonthUse);
        model.addAttribute("lastMonthUse", lastMonthUse);
        model.addAttribute("usagePercentage", usagePercentage);
        model.addAttribute("totalCustomers", customerService.countAllCustomers());
        model.addAttribute("totalProcessedBikes", testReportService.countAllReports());
        model.addAttribute("monthlyBikeDiff", percentage);
        model.addAttribute("thisMonthUse", thisMonthUse);
        model.addAttribute("lastMonthUse", lastMonthUse);
        model.addAttribute("testBenchLabels", testBenchLabels);
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "dashboard");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());
        model.addAttribute("maintenanceBenches", testBenchService.getBenchesByStatus(BenchStatus.OUT_OF_ORDER));
        model.addAttribute("newBenches", testBenchService.getBenchesByStatus(BenchStatus.WAITING_APPROVAL));
        model.addAttribute("testsPerBenchJson", testReportService.getTestsPerBenchJson());
        model.addAttribute("errorsThisMonth", errorsThisMonth);
        model.addAttribute("errorsLastMonth", errorsLastMonth);
        model.addAttribute("errorGrowth", errorGrowth);
        model.addAttribute("testErrors", testErrors);
        model.addAttribute("pendingTechnicians", technicianService.getPendingTechnicians());
        model.addAttribute("pendingWorkshopOwners", workshopOwnerService.getPendingWorkshopOwners());

        return "admin/dashboard";
    }

    @GetMapping("/workshop")
    public String addWorkshop(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "workshop");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
        model.addAttribute("workshops", workshopService.findAll());

        return "admin/workshop";

    }

    @GetMapping("/users")
    public String getUsers(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
        model.addAttribute("technicians", technicianService.getAllTechniciansWithWorkshop());
        model.addAttribute("role", "admin");
        model.addAttribute("customers", customerService.getAllCustomers());

        return "admin/users";
    }

    @GetMapping("/bikes")
    public String getBikes(@RequestParam(defaultValue = "1") int page, @AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        List<Ebike> bikes = ebikeService.getAllEBikesWithEBikeModel();
        Map<Long, Test> latestTests = new HashMap<>();

        for (Ebike bike : bikes) {
            if (bike.getTests() != null && !bike.getTests().isEmpty()) {
                List<Test> sortedTests = new ArrayList<>(bike.getTests());
                sortedTests.sort(Comparator.comparing(Test::getDate).reversed());
                latestTests.put(bike.getEbikeId(), sortedTests.get(0));
            }
        }

        int pageSize = 10;
        long totalBikes = bikes.size();
        int totalPages = (int) Math.ceil((double) totalBikes / pageSize);

        if (page < 1) page = 1;
        if (page > totalPages) page = totalPages;

        int fromIndex = (page - 1) * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, bikes.size());

        List<Ebike> paginatedBikes = bikes.subList(fromIndex, toIndex);

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("bikes", paginatedBikes);
        model.addAttribute("latestTests", latestTests);
        model.addAttribute("pages", "bikes");
        model.addAttribute("role", "admin");

        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        return "admin/bikes";
    }


    @GetMapping("/benches")
    public String getBenches(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "benches");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        model.addAttribute("benches", testBenchService.getAllBenches());

        return "admin/benches";
    }

    @GetMapping("/active-benches")
    public String getActiveBenches(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "active-benches");
        model.addAttribute("benches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE));

        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        return "admin/activeBenches";
    }

    @GetMapping("/approvetechnician")
    public String acceptUser(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        return "/admin/users/approveTechnician";
    }

    @GetMapping("/approveworkshopowner")
    public String approveWorkshopOwner(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        return "admin/users/approveWorkshopOwner";
    }

    @GetMapping("/user/{type}")
    @Transactional
    public String getUserProfile(@PathVariable String type,
                                 @RequestParam Long userId,
                                 @AuthenticationPrincipal UserDetailsImpl user,
                                 Model model) {

        if (user == null) {
            return "redirect:/login";
        }

        AdminViewModel admin = adminService.getAdminById(user.getUserId())
                .map(adm -> new AdminViewModel(adm.getUserId(), adm.getFirstName(), adm.getLastName()))
                .orElseThrow();

        model.addAttribute("headerRole", "admin");
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());


        switch (type.toLowerCase()) {
            case "technician" -> {
                var technician = technicianService.getTechnicianById(userId)
                        .orElseThrow(() -> new IllegalArgumentException("Technician not found"));
                model.addAttribute("technician", technician);
                model.addAttribute("pages", "user-profile-technician");
                return "userProfile";
            }
            case "workshopowner" -> {
                var workshopOwner = workshopOwnerService
                        .getWorkShopOwnerWithWorkShops(userId)
                        .orElseThrow(() -> new IllegalArgumentException("Workshop Owner not found"));
                model.addAttribute("workshopOwner", workshopOwner);
                model.addAttribute("pages", "user-profile-workshopOwner");
                model.addAttribute("workShops", workshopOwner.getWorkShops());
                return "userProfile";
            }
            case "customer" -> {
                var customer = customerService
                        .getCustomerWithEbikesAndModelById(userId)
                        .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
                model.addAttribute("customer", customer);
                model.addAttribute("pages", "user-profile-customer");
                model.addAttribute("ebikes", customer.getEbikes());
                return "userProfile";
            }
            default -> throw new IllegalArgumentException("Invalid user type");
        }

    }

    @PostMapping("/deleteWorkshopOwner")
    public String deleteWorkshopOwner(@RequestParam Long workshopOwnerId) {
        workshopOwnerService.deleteWorkshopOwner(workshopOwnerId);
        return "redirect:/admin/users";
    }

    @PostMapping("/deleteTechnician")
    public String deleteTechnician(@RequestParam Long technicianId) {
        technicianService.deleteTechnician(technicianId);
        return "redirect:/admin/users";
    }

    @PostMapping("/deleteCustomer")
    public String deleteCustomer(@RequestParam Long customerId) {
        customerService.deleteCustomer(customerId);
        return "redirect:/admin/users";
    }

    @PostMapping("/deleteWorkshop")
    public String deleteWorkshop(@RequestParam Long workshopId) {
        workshopService.deleteWorkshop(workshopId);
        return "redirect:/admin/workshop";
    }

    @PostMapping("/deleteActiveBench")
    public String deleteBench(@RequestParam Long activeBenchId) {
        testBenchService.deleteBench(activeBenchId);
        return "redirect:/admin/active-benches";
    }
    @PostMapping("/deleteBike")
    public String deleteBike(@RequestParam Long bikeId) {
        ebikeService.deleteBike(bikeId);
        return "redirect:/admin/bikes";
    }

    @PostMapping("deleteUser")
    public String deleteUser(@RequestParam Long userId) {
        userService.deleteUser(userId);
        return "redirect:/admin/users";
    }

    @GetMapping("/benches/{benchID}")
    public String getBenchReport(@AuthenticationPrincipal UserDetailsImpl user, Model model, @PathVariable Long benchID) {
        if (user == null) {
            return "redirect:/login";
        }

        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        TestBench testBench = testBenchService.getBenchWithComponents(benchID).orElseThrow(() -> new IllegalArgumentException("Bench not found"));
        model.addAttribute("bench", testBench);

        List<TestError> testErrors = testErrorService.getErrorsByBench(benchID);

        model.addAttribute("errors", testErrors);
        model.addAttribute("failedTests", testBenchService.getFailedTests(testBench.getSerialNumber()));
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "benches");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        model.addAttribute("benches", testBenchService.getAllBenches());

        return "admin/bench-report";
    }

}
