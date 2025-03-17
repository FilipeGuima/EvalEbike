package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.services.*;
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
    private final EBikeService ebikeService;
    private final TestBenchService testBenchService;
    private final TechnicianService technicianService;

    public AdminController(AdminService adminService, WorkshopOwnerService workshopOwnerService, WorkshopService workshopService, EBikeService ebikeService, TestBenchService testBenchService, TechnicianService technicianService) {
        this.adminService = adminService;
        this.workshopService = workshopService;
        this.workshopOwnerService = workshopOwnerService;
        this.ebikeService = ebikeService;
        this.testBenchService = testBenchService;
        this.technicianService = technicianService;
    }

    @GetMapping
    public String getDashboard(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "dashboard");
        model.addAttribute("number_benches", testBenchService.getAllBenches().size());
        model.addAttribute("numer_active_benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        return "/admin/dashboard";
    }

    @GetMapping("/workshop")
    public String addWorkshop(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "workshop");
        model.addAttribute("number_benches", testBenchService.getAllBenches().size());
        model.addAttribute("numer_active_benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
        model.addAttribute("workshops", workshopService.findAll());
        return "/admin/workshop";
    }

    @GetMapping("/users")
    public String getUsers(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "users");
        model.addAttribute("number_benches", testBenchService.getAllBenches().size());
        model.addAttribute("numer_active_benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
        model.addAttribute("technicians", technicianService.getAllTechniciansWithWorkshop());
        return "/admin/users";
    }

    @GetMapping("/bikes")
    public String getBikes(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "bikes");
        model.addAttribute("number_benches", testBenchService.getAllBenches().size());
        model.addAttribute("numer_active_benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("bikes", ebikeService.getAllEbikes());

        return "/admin/bikes";
    }

    @GetMapping("/benches")
    public String getBenches(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "benches");
        model.addAttribute("number_benches", testBenchService.getAllBenches().size());
        model.addAttribute("numer_active_benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("benches", testBenchService.getAllBenches());

        return "/admin/benches";
    }

    @GetMapping("/active-benches")
    public String getActiveBenches(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "active-benches");
        model.addAttribute("benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE));

        model.addAttribute("number_benches", testBenchService.getAllBenches().size());
        model.addAttribute("numer_active_benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        return "/admin/activeBenches";
    }
    @GetMapping("/acceptuser")
    public String acceptUser(Model model) {
        Admin admin = adminService.getAdminById(1L).orElse(new Admin());
        model.addAttribute("admin", admin);
        model.addAttribute("pages", "users");
        model.addAttribute("number_benches", testBenchService.getAllBenches().size());
        model.addAttribute("numer_active_benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());

        return "/admin/acceptUser";
    }
}
