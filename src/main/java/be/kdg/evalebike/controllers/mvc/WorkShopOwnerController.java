package be.kdg.evalebike.controllers.mvc;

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


    @Autowired
    public WorkShopOwnerController(WorkshopOwnerService workshopOwnerService, EBikeService ebikeService,
                                   CustomerService customerService, UserService userService,
                                   TestBenchService testBenchService, WorkshopService workshopService,
                                   EBikeModelService eBikeModelService, TechnicianService technicianService, TestReportService testReportService) {
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.customerService = customerService;
        this.userService = userService;
        this.testBenchService = testBenchService;
        this.workshopService = workshopService;
        this.eBikeModelService = eBikeModelService;
        this.technicianService = technicianService;
        this.testReportService = testReportService;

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
        List<Technician> unassignedTechnicians = technicianService.getUnassignedTechnicians();

        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());
        model.addAttribute("unassignedTechnicians", unassignedTechnicians);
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

        List<Test> activeTests = ebikeService.getActiveTestsInOwnerWorkshops(workshopOwner.id());
        if (activeTests == null) {
            activeTests = List.of();
        }

        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "bikes");
        model.addAttribute("numberBenches", testBenchService.getTestBenchesByWorkshopOwnerId(workshopOwner.id()).size());
        model.addAttribute("numberActiveBenches", testBenchService.getTestBenchesByWorkshopOwnerIdActive(workshopOwner.id()).size());
        model.addAttribute("activeTests", activeTests);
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
                .orElseThrow();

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

    // TODO: FIX WORKSHOP OWNER NAME ON HEADER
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
        return "/userProfile";
    }

}
