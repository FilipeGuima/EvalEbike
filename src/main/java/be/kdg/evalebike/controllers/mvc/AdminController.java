package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.AdminViewModel;
import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private static final Logger log = LoggerFactory.getLogger(AdminController.class);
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
    public String getDashboard(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "dashboard");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        return "/admin/dashboard";
    }

    @GetMapping("/workshop")
    public String addWorkshop(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "workshop");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
        model.addAttribute("workshops", workshopService.findAll());
        return "/admin/workshop";
    }

    @GetMapping("/users")
    public String getUsers(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("workshopOwners", workshopOwnerService.getAllWorkshopOwner());
        model.addAttribute("technicians", technicianService.getAllTechniciansWithWorkshop());
        return "/admin/users";
    }

    @GetMapping("/bikes")
    public String getBikes(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "bikes");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("bikes", ebikeService.getAllEBikesWithEBikeModel());

        return "/admin/bikes";
    }

    @GetMapping("/benches")
    public String getBenches(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "benches");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        model.addAttribute("benches", testBenchService.getAllBenches());

        return "/admin/benches";
    }

    @GetMapping("/active-benches")
    public String getActiveBenches(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();
        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "active-benches");
        model.addAttribute("benches", testBenchService.getBenchesActive(BenchStatus.ACTIVE));

        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        return "/admin/activeBenches";
    }

    @GetMapping("/technician")
    public String detailUser(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());


        return "/admin/users/technicianDetail";
    }
    @GetMapping("/approvetechnician")
    public String acceptUser(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        return "/admin/users/approveTechnician";
    }

    @GetMapping("/workshopowner")
    public String detailWorkshopOwner(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        return "/admin/users/workshopOwnerDetail";
    }

    @GetMapping("/approveworkshopowner")
    public String approveWorkshopOwner(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        AdminViewModel admin = adminService.getAdminById(user.getUserId()).map(adm -> new AdminViewModel(
                adm.getUserId(), adm.getFirstName(), adm.getLastName())).orElseThrow();

        model.addAttribute("admin", admin.firstName() + " " + admin.lastName());
        model.addAttribute("pages", "users");
        model.addAttribute("numberBenches", testBenchService.getAllBenches().size());
        model.addAttribute("numberActiveBenches", testBenchService.getBenchesActive(BenchStatus.ACTIVE).size());

        return "/admin/users/approveWorkshopOwner";
    }
}
