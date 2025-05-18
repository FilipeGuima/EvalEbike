package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.AdminViewModel;
import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(AdminController.class);


    public AdminController(AdminService adminService, WorkshopOwnerService workshopOwnerService, WorkshopService workshopService, EBikeService ebikeService, TestBenchService testBenchService, TechnicianService technicianService, CustomerService customerService, TestReportService testReportService, TestService testService) {
        this.adminService = adminService;
        this.workshopService = workshopService;
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.testBenchService = testBenchService;
        this.technicianService = technicianService;
        this.customerService = customerService;
        this.testReportService = testReportService;
        this.testService = testService;

    }

    @GetMapping
    public String getDashboard(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "dashboard");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        model.addAttribute("maintenanceBenches", testBenchService.getBenchesByStatus(BenchStatus.OUT_OF_ORDER));
        model.addAttribute("newBenches", testBenchService.getBenchesByStatus(BenchStatus.WAITING_APPROVAL));

        model.addAttribute("testsPerBenchJson", testReportService.getTestsPerBenchJson());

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
        double percentage;
        if (lastMonthBikes > 0) {
            percentage = ((currentMonthBikes - lastMonthBikes) * 100.0) / lastMonthBikes;
        } else {
            percentage = 100.0;
        }

        model.addAttribute("totalProcessedBikes", testReportService.countAllReports());

        model.addAttribute("monthlyBikeDiff", percentage);

        model.addAttribute("thisMonthUse", thisMonthUse);
        model.addAttribute("lastMonthUse", lastMonthUse);

        return "/admin/dashboard";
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

        return "/admin/workshop";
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

        return "/admin/users";
    }

    @GetMapping("/bikes")
    public String getBikes(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "bikes");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

        model.addAttribute("bikes", ebikeService.getAllEBikesWithEBikeModelAndTests());

        return "/admin/bikes";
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

        return "/admin/benches";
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

        return "/admin/activeBenches";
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

        return "/admin/users/approveWorkshopOwner";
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
                return "/userProfile";
            }
            case "workshopowner" -> {
                var workshopOwner = workshopOwnerService
                        .getWorkShopOwnerWithWorkShops(userId)
                        .orElseThrow(() -> new IllegalArgumentException("Workshop Owner not found"));
                model.addAttribute("workshopOwner", workshopOwner);
                model.addAttribute("pages", "user-profile-workshopOwner");
                model.addAttribute("workShops", workshopOwner.getWorkShops());
                return "/userProfile";
            }
            case "customer" -> {
                var customer = customerService
                        .getCustomerWithEbikesById(userId)
                        .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
                model.addAttribute("customer", customer);
                model.addAttribute("pages", "user-profile-customer");
                model.addAttribute("ebikes", customer.getEbikes());
                return "/userProfile";
            }
            default -> throw new IllegalArgumentException("Invalid user type");
        }

    }


    @GetMapping("/test-history")
    public String viewAllTestHistory(
            @RequestParam(required = false) String search_param,
            @RequestParam(required = false) String search_term,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @AuthenticationPrincipal UserDetailsImpl user,
            Model model) {

        if (user == null) {
            return "redirect:/login";
        }

        String workshop = "";
        String technician = "";

        switch (search_param != null ? search_param : "") {
            case "workshop" -> workshop = search_term != null ? search_term : "";
            case "technician" -> technician = search_term != null ? search_term : "";
            case "all" -> {
                workshop = technician = search_term != null ? search_term : "";
            }
        }

        // Setting default dates if null
        LocalDate effectiveStart = startDate != null ? startDate : LocalDate.of(2000, 1, 1);
        LocalDate effectiveEnd = endDate != null ? endDate : LocalDate.of(2100, 1, 1);

        List<Test> tests = testService.searchTests(workshop, technician, effectiveStart, effectiveEnd);

        AdminViewModel admin = adminService.getAdminById(user.getUserId())
                .map(a -> new AdminViewModel(a.getUserId(), a.getFirstName(), a.getLastName()))
                .orElseThrow();

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("headerRole", "admin");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        model.addAttribute("tests", tests);
        model.addAttribute("search_param", search_param);
        model.addAttribute("search_term", search_term);
        model.addAttribute("pages", "test-history");

        return "admin/test-history";
    }


}
