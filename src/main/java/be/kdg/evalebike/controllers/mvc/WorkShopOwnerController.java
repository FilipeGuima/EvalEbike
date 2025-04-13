package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.api.dtos.WorkshopDto;
import be.kdg.evalebike.controllers.mvc.viewmodels.AdminViewModel;
import be.kdg.evalebike.controllers.mvc.viewmodels.WorkshopOwnerViewModel;
import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import be.kdg.evalebike.services.WorkshopOwnerService;
import jakarta.transaction.Transactional;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @Autowired
    public WorkShopOwnerController(WorkshopOwnerService workshopOwnerService, EBikeService ebikeService,
                                   CustomerService customerService, UserService userService,
                                   TestBenchService testBenchService,  WorkshopService workshopService,
                                   EBikeModelService eBikeModelService) {
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.customerService = customerService;
        this.userService = userService;
        this.testBenchService = testBenchService;
        this.workshopService = workshopService;
        this.eBikeModelService = eBikeModelService;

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

        Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());

        if (workshopOwner.isPresent()) {
            model.addAttribute("workshopOwner", workshopOwner.get());
            // Assuming you have a method to get customers related to the workshop owner
            model.addAttribute("customers", customerService.getAllCustomers());
        }

        model.addAttribute("pages", "customers");
        model.addAttribute("title", "Customers");
        return "workShopOwner/workShopOwnerUsers";
    }

    @GetMapping("/bikes")
    public String showBikes(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());
        if (workshopOwner.isPresent()) {
            model.addAttribute("workshopOwner", workshopOwner.get());
            List<Ebike> bikes = ebikeService.getAllEbikes();


            //     bikes.forEach(bike -> Hibernate.initialize(bike.getEbikeModel()));
            model.addAttribute("bikes", bikes);
        }
        model.addAttribute("title", "Bikes");
        return "workShopOwner/workShopOwnerBikes";
    }

    @DeleteMapping("/bikes/{id}")
    public String deleteBike(@PathVariable Long id) {
        ebikeService.deleteEBike(id);
        return "redirect:/workshopowner/workShopOwnerBikes";
    }

    @GetMapping("/users")
    public String showUsers(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());
        if (workshopOwner.isPresent()) {
            model.addAttribute("workshopOwner", workshopOwner.get());
            model.addAttribute("pages", "users");
            model.addAttribute("title", "Users");
            return "workShopOwner/workShopOwnerUsers";
        } else {
            return "redirect:/login";
        }
    }

    @GetMapping("/workshop")
    public String showWorkshop(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        WorkshopOwnerViewModel workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId())
                .map(owner -> new WorkshopOwnerViewModel(owner.getUserId(), owner.getFirstName(), owner.getLastName()))
                .orElseThrow();

        model.addAttribute("workshopOwner", workshopOwner.firstName() + " " + workshopOwner.lastName());
        model.addAttribute("pages", "workshop");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
        model.addAttribute("workshops", workshopService.findAll());

        return "/workshopowner/workshopownerworkshop";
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
