//package be.kdg.evalebike.controllers.mvc;
//
//import be.kdg.evalebike.domain.WorkShopOwner;
//import be.kdg.evalebike.services.WorkshopOwnerService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import java.util.Optional;
//
//@Controller
//public class WorkShopOwnerController {
//
//    private final WorkshopOwnerService workshopOwnerService;
//
//    @Autowired
//    public WorkShopOwnerController(WorkshopOwnerService workshopOwnerService) {
//        this.workshopOwnerService = workshopOwnerService;
//    }
//
//    @GetMapping("/customer")
//    public String addWorkShopOwner(@RequestParam("id") Long id, Model model) {
//        Optional<WorkShopOwner> workshopOwner = workshopOwnerService.getWorkshopOwner(id);
//
//        if (workshopOwner.isPresent()) {
//            model.addAttribute("workshopOwner", workshopOwner.get());
//        } else {
//            model.addAttribute("errorMessage", "Workshop Owner not found.");
//        }
//
//        model.addAttribute("pages", "customers");
//        return "/workShopOwner/workShopOwnerDashboard.html";
//    }
//}
