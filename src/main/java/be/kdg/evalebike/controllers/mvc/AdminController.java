package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.services.AdminService;
import be.kdg.evalebike.services.WorkshopOwnerService;
import be.kdg.evalebike.services.WorkshopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final AdminService adminService;
    private final WorkshopOwnerService workshopOwnerService;
    private final WorkshopService workshopService;

    public AdminController(AdminService adminService, WorkshopOwnerService workshopOwnerService, WorkshopService workshopService) {
        this.adminService = adminService;
        this.workshopService = workshopService;
        this.workshopOwnerService = workshopOwnerService;
    }


    @GetMapping("/workshop")
    public String addWorkshop(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "workshop");
        model.addAttribute("workshopOwners", workshopOwnerService.findAll());
        model.addAttribute("workshops", workshopService.findAll());
        return "/admin/workshop";
    }

    @GetMapping
    public String getDashboard(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "dashboard");

        return "/admin/dashboard";
    }
}
