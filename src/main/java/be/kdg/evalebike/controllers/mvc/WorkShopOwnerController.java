package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.api.dtos.NewWorkshopDto;
import be.kdg.evalebike.controllers.mvc.viewmodels.AdminViewModel;
import be.kdg.evalebike.controllers.mvc.viewmodels.WorkshopOwnerViewModel;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import be.kdg.evalebike.services.WorkshopOwnerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());
        return "workShopOwner/workShopOwnerDashboard";
    }

    @GetMapping("/customers")
    public String showCustomers(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("customers", customerService.getAllCustomers());
        model.addAttribute("technicians", technicianService.getAllTechniciansWithWorkshop());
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

        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "bikes");
   //       model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
   //     model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());
        model.addAttribute("bikes", ebikeService.getAllEBikesWithEBikeModel());

        model.addAttribute("title", "Bikes");
        return "workShopOwner/workShopOwnerBikes";
    }

    @DeleteMapping("/bikes/{id}")
    public String deleteBike(@PathVariable Long id) {
        ebikeService.deleteEBike(id);
        return "redirect:/workshopowner/workShopOwnerBikes";
    }

//    @GetMapping("/workshop")
//    public String showWorkshop(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
//        if (user == null) {
//            return "redirect:/login";
//        }
//
//        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
//                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
//                .orElseThrow();
//
//        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
//        model.addAttribute("pages", "workshop");
//        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
//        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());
//
//        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
//        model.addAttribute("workshops", workshopService.findAll());
//
//        return "/workshopowner/workshopownerworkshop";
//    }

    @GetMapping("/workshop")
    public String showWorkshops(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();


        Long ownerId = user.getUserId();
        List<WorkShop> workshops = workshopService.getWorkshopsByOwner(ownerId);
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
        } Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());
        if (workshopOwner.isPresent()) {

            model.addAttribute("workshopOwner", workshopOwner.get());
            model.addAttribute("pages", "benches");
            model.addAttribute("title", "Benches");
            return "workShopOwner/workShopOwnerBenches";
        } else {
            return "redirect:/login";
        }
    }

    @GetMapping("/activeBenches")
    public String showActiveBenches(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        } Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());
        if (workshopOwner.isPresent()) {

            model.addAttribute("workshopOwner", workshopOwner.get());
            model.addAttribute("pages", "activeBenches");
            model.addAttribute("title", "Active Benches");
            return "workShopOwner/workShopOwnerActiveBenches";
        } else {
            return "redirect:/login";
        }
    }
}
