package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.services.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/workshop")
    public String addWorkshop(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "workshop");
        return "/addWorkshop";
    }
}
