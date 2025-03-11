package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.services.TechnicianService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/technician")
public class TechnicianController {
    private final TechnicianService technicianService;

    public TechnicianController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }

    @GetMapping("/customer")
    public String customerDetails(Model model) {
        Technician technician = technicianService.getTechnicianById(1L).orElse(new Technician());
        model.addAttribute("Technician", technician);
        return "/technician/addCustomer";
    }

    @GetMapping("/viewCustomer")
    public String viewCustomers(Model model) {
        return "/technician/yourCustomer";
    }
}