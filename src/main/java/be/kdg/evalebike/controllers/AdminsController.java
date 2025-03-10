package be.kdg.evalebike.controllers;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.services.AdminService;
import ch.qos.logback.core.model.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admins")
public class AdminsController {
    private final AdminService adminService;
    public AdminsController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public String findAll(Model model) {
        return "/addWorkshop";
    }


    @GetMapping("/{id}")
    public Optional<Admin> getAdminById(@PathVariable Long id) {
        return adminService.getAdminById(id);
    }
}
