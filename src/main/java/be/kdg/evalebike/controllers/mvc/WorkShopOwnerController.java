package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.api.dtos.EbikeDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeIdDto;
import be.kdg.evalebike.controllers.mvc.viewmodels.AdminViewModel;
import be.kdg.evalebike.controllers.mvc.viewmodels.WorkshopOwnerViewModel;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import be.kdg.evalebike.services.WorkshopOwnerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;


@Controller
@RequestMapping("/workshopowner")
public class WorkShopOwnerController {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(WorkShopOwnerController.class);
    private final WorkshopOwnerService workshopOwnerService;
    private final EBikeService ebikeService;
    private final CustomerService customerService;
    private final UserService userService;
    private final TestBenchService testBenchService;
    private final WorkshopService workshopService;
    private final EBikeModelService eBikeModelService;
    private final TechnicianService technicianService;
    private final TestReportService testReportService;
    private final TestService testService;
    private final TestErrorService testErrorService;


    @Autowired
    public WorkShopOwnerController(WorkshopOwnerService workshopOwnerService, EBikeService ebikeService,
                                   CustomerService customerService, UserService userService,
                                   TestBenchService testBenchService, WorkshopService workshopService,
                                   EBikeModelService eBikeModelService, TechnicianService technicianService, TestReportService testReportService, TestService testService, TestErrorService testErrorService) {
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.customerService = customerService;
        this.userService = userService;
        this.testBenchService = testBenchService;
        this.workshopService = workshopService;
        this.eBikeModelService = eBikeModelService;
        this.technicianService = technicianService;
        this.testReportService = testReportService;

        this.testService = testService;
        this.testErrorService = testErrorService;
    }

    @GetMapping
    public String getDashboard(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        List<Test> activeTests = ebikeService.getActiveTestsInOwnerWorkshops(workshopOwner.id());
        if (activeTests == null) {
            activeTests = List.of();
        }

        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "dashboard");
        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());

        model.addAttribute("maintenanceBenches", testBenchService.getBenchesByStatusandID(BenchStatus.OUT_OF_ORDER,workshopOwner.id()));
        model.addAttribute("newBenches", testBenchService.getBenchesByStatusandID(BenchStatus.WAITING_APPROVAL,workshopOwner.id()));

        model.addAttribute("testsPerBenchJson", testReportService.getTestsPerBenchAndIdJson(workshopOwner.id()));

        Map<String, Long> uptimeStats = new HashMap<>();
        for (BenchStatus status : BenchStatus.values()) {
            List<TestBench> benches = testBenchService.getBenchesByStatusandID(status,workshopOwner.id()); // not working atm
            uptimeStats.put(status.name(), (long) benches.size());
        }
        try {
            model.addAttribute("uptimeStatsJson", new ObjectMapper().writeValueAsString(uptimeStats));
        } catch (JsonProcessingException e) {
            logger.error("Failed to serialize uptimeStats", e);
            model.addAttribute("uptimeStatsJson", "{}");
        }

        long totalTests = testReportService.countAllReportsForWorkshopOwner(workshopOwner.id());
        long new_customers = workshopOwnerService.countEbikeByCustomerId(workshopOwner.id());
        long bikes = ebikeService.countEbikeByUserId(workshopOwner.id());

        model.addAttribute("totalProcessedBikes", bikes);
        model.addAttribute("thisMonthUse", totalTests);
        model.addAttribute("new_customers",new_customers);
        return "workShopOwner/workShopOwnerDashboard";
    }


    @GetMapping("/technicians")
    public String showCustomers(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        Long ownerId = user.getUserId();
        List<WorkShop> workshops = workshopService.getWorkshopsByOwner(ownerId).orElseThrow();
        List<Long> workshopIds = workshops.stream().map(WorkShop::getWorkshopId).toList();
        List<Technician> technicians = technicianService.getTechniciansByOwnerWorkshops(workshopIds);
       // List<Technician> unassignedTechnicians = technicianService.getUnassignedTechnicians();

        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());
       // model.addAttribute("unassignedTechnicians", unassignedTechnicians);
        model.addAttribute("workshops", workshops);
        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("technicians", technicians);
        model.addAttribute("pages", "customers");
        model.addAttribute("title", "Customers");
        return "workShopOwner/workShopOwnerUsers";
    }

    @GetMapping("/bikes")
    public String showBikes(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        List<EbikeIdDto> ebike = ebikeService.getEbikeByUserId(workshopOwner.id());

        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "bikes");
        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());
        model.addAttribute("ebike", ebike);
        model.addAttribute("title", "Bikes");
        return "workShopOwner/workShopOwnerBikes";
    }

    @GetMapping("/workshop")
    public String showWorkshops(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();


        Long ownerId = user.getUserId();
        List<WorkShop> workshops = workshopService.getWorkshopsByOwner(ownerId).orElseThrow();
        List<Long> workshopIds = workshops.stream().map(WorkShop::getWorkshopId).toList();
        List<Technician> technicians = technicianService.getTechniciansByOwnerWorkshops(workshopIds);

        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());
        model.addAttribute("pages", "workshop");
        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("workshops", workshops);
        model.addAttribute("technicians", technicians);
        return "workShopOwner/workShopOwnerWorkshop";
    }

    @GetMapping("/benches")
    public String showBenches(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow(() -> new RuntimeException("Workshop owner not found for user ID: " + user.getUserId()));
        ;

        List<WorkShop> workshops = workshopService.getWorkshopsByOwner(workshopOwner.id()).orElseThrow();
        List<Long> workshopIds = workshops.stream()
                .map(WorkShop::getWorkshopId)
                .toList();
        List<TestBench> testBenches = testBenchService.getDetailedTestBenchesByWorkshopIds(workshopIds);

        model.addAttribute("workshops",  workshops);
        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("testBenches", testBenches);
        model.addAttribute("pages", "benches");
        model.addAttribute("title", "Benches");
        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());
        return "workShopOwner/workShopOwnerBenches";
    }

    @GetMapping("/activeBenches")
    public String showActiveBenches(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        List<WorkShop> workshops = workshopService.getWorkshopsByOwner(workshopOwner.id()).orElseThrow();
        List<Long> workshopIds = workshops.stream()
                .map(WorkShop::getWorkshopId)
                .toList();
        List<TestBench> activeBenches = testBenchService.getActiveTestBenchesByWorkshopIds(workshopIds);

        model.addAttribute("benches", activeBenches);
        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "activeBenches");
        model.addAttribute("title", "Active Benches");
        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());

        return "workShopOwner/workShopOwnerActiveBenches";
    }

    @GetMapping("/technicians/unassigned")
    public String showUnassignedTechnicians(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        List<Technician> unassignedTechnicians = technicianService.getUnassignedTechnicians();

        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("unassignedTechnicians", unassignedTechnicians);
        model.addAttribute("pages", "technicians");
        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());
        return "workShopOwner/workShopOwnerUsers";
    }

    @PostMapping("/technicians/assign")
    public String assignTechnicianToWorkshop(@RequestParam Long technicianId, @RequestParam Long workshopId) {
        technicianService.assignTechnicianToWorkshop(technicianId, workshopId);
        return "redirect:/workshopowner/technicians";
    }

    @GetMapping("/user/{type}")
    @Transactional
    public String getTechnicianProfileForWorkshopOwner(@RequestParam Long userId,
                                                       @AuthenticationPrincipal UserDetailsImpl user,
                                                       Model model, @PathVariable String type) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        List<Long> ownerWorkshopIds = workshopService.getWorkshopsByOwner(workshopOwner.id())
                .orElseThrow()
                .stream()
                .map(WorkShop::getWorkshopId)
                .toList();

        Technician technician = technicianService.getTechnicianById(userId)
                .filter(t -> t.getWorkshop() != null && ownerWorkshopIds.contains(t.getWorkshop().getWorkshopId()))
                .orElseThrow(() -> new IllegalArgumentException("Technician not accessible by this Workshop Owner"));

        var fullWorkshopOwner = workshopOwnerService
                .getWorkShopOwnerWithWorkShops(user.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("Workshop Owner not found"));
        model.addAttribute("headerRole", "workshopowner");
        model.addAttribute("workshopOwner", fullWorkshopOwner.getFirstName() + " " + fullWorkshopOwner.getLastName());
        model.addAttribute("technician", technician);
        model.addAttribute("pages", "user-profile-technician");
        model.addAttribute("workshopOwner", workshopOwnerService
                .getWorkShopOwnerWithWorkShops(user.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("Workshop Owner not found")));
        return "userProfile";
    }


    @GetMapping("/benches/{benchID}")
    public String getBenchReport(@AuthenticationPrincipal UserDetailsImpl user, Model model, @PathVariable Long benchID) {
        if (user == null) {
            return "redirect:/login";
        }
        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        TestBench testBench = testBenchService.getBenchWithComponents(benchID).orElseThrow(() -> new IllegalArgumentException("Bench not found"));
        model.addAttribute("bench", testBench);
        List<TestError> testErrors = testErrorService.getErrorsByBench(benchID);

        model.addAttribute("errors", testErrors);
        model.addAttribute("failedTests", testBenchService.getFailedTests(testBench.getSerialNumber()));
        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "benches");
        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());

        model.addAttribute("benches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()));

        return "workShopOwner/workShopOwnerReportBench";
    }


}
