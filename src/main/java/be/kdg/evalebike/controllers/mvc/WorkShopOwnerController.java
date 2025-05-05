package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.WorkshopOwnerViewModel;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import be.kdg.evalebike.services.WorkshopOwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/workshopowner")
public class WorkShopOwnerController {

    private final WorkshopOwnerService workshopOwnerService;
    private final EBikeService ebikeService;
    private final CustomerService customerService;
    private final UserService userService;
    private final TestBenchService testBenchService;
    private final WorkshopService workshopService;
    private final EBikeModelService eBikeModelService;
    private final TechnicianService technicianService;


    @Autowired
    public WorkShopOwnerController(WorkshopOwnerService workshopOwnerService, EBikeService ebikeService,
                                   CustomerService customerService, UserService userService,
                                   TestBenchService testBenchService, WorkshopService workshopService,
                                   EBikeModelService eBikeModelService, TechnicianService technicianService) {
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.customerService = customerService;
        this.userService = userService;
        this.testBenchService = testBenchService;
        this.workshopService = workshopService;
        this.eBikeModelService = eBikeModelService;
        this.technicianService = technicianService;
    }


    @GetMapping("")
    public String getDashboard(@AuthenticationPrincipal UserDetailsImpl user, Model model) {

        Optional<WorkShopOwner> optionalWorkshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());
        if (optionalWorkshopOwner.isEmpty()) {
            return "redirect:/login";
        }
        WorkshopOwnerViewModel workshopOwner = new WorkshopOwnerViewModel(
                optionalWorkshopOwner.get().getUserId(),
                optionalWorkshopOwner.get().getFirstName(),
                optionalWorkshopOwner.get().getLastName()
        );

        List<WorkShop> workshops = optionalWorkshopOwner.get().getWorkShops();

        model.addAttribute("workshopowner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "dashboard");
        model.addAttribute("workshops", workshops);
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());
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
        model.addAttribute("activeTests", activeTests);
        model.addAttribute("title", "Bikes");
        return "workShopOwner/workShopOwnerBikes";
    }

    @DeleteMapping("/bikes/{id}")
    public String deleteBike(@PathVariable Long id) {
        ebikeService.deleteEBike(id);
        return "redirect:/workshopowner/workShopOwnerBikes";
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
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());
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
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesByStatus(BenchStatus.ACTIVE).size());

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
        return "workShopOwner/workShopOwnerUsers";
    }

    @PostMapping("/technicians/assign")
    public String assignTechnicianToWorkshop(@RequestParam Long technicianId, @RequestParam Long workshopId) {
        technicianService.assignTechnicianToWorkshop(technicianId, workshopId);
        return "redirect:/workshopowner/technicians";
    }
}
