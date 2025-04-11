package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.CustomerService;
import be.kdg.evalebike.services.EBikeService;
import be.kdg.evalebike.services.WorkshopOwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/workshopowner")
public class WorkShopOwnerController {

    private  WorkshopOwnerService workshopOwnerService;
    private  EBikeService ebikeService;
    private  CustomerService customerService;

    @Autowired
    public WorkShopOwnerController(WorkshopOwnerService workshopOwnerService, EBikeService ebikeService, CustomerService customerService) {
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.customerService = customerService;
    }

    @GetMapping("")
    public String showCustomerDashboard(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());

        if (workshopOwner.isPresent()) {
            model.addAttribute("workshopOwner", workshopOwner.get());
        }

        model.addAttribute("pages", "dashboard");
        model.addAttribute("title", "Dashboard");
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
        return "workShopOwner/customers";
    }

    @GetMapping("/bikes")
    public String showBikes(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwnerByUserId(user.getUserId());

        if (workshopOwner.isPresent()) {
            model.addAttribute("workshopOwner", workshopOwner.get());
            // Assuming you have a method to get bikes related to the workshop owner
            model.addAttribute("bikes", ebikeService.getAllEbikes());
        }

        model.addAttribute("pages", "bikes");
        model.addAttribute("title", "Bikes");
        return "workShopOwner/bikes";
    }

    @DeleteMapping("/bikes/{id}")
    public String deleteBike(@PathVariable Long id) {
        ebikeService.deleteEBike(id);
        return "redirect:/workshopowner/bikes";
    }


}
