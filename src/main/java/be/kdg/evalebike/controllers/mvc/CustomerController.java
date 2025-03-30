package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewModels.AdminViewModel;
import be.kdg.evalebike.controllers.mvc.viewModels.CustomerViewModel;
import be.kdg.evalebike.controllers.mvc.viewModels.EBikeViewModel;
import be.kdg.evalebike.controllers.mvc.viewModels.TestReportViewModel;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.CustomerService;
import be.kdg.evalebike.services.EBikeService;
import com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/customer")
public class CustomerController {
    private final CustomerService customerService;
    private final EBikeService ebikeService;

    public CustomerController(CustomerService customerService, EBikeService ebikeService) {
        this.customerService = customerService;
        this.ebikeService = ebikeService;
    }

    @GetMapping
    public String getBikes(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        CustomerViewModel customer = customerService.getCustomerById(user.getUserId())
                .map(cus -> new CustomerViewModel(cus.getUserId(), cus.getFirstName(), cus.getLastName()))
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        List<EBikeViewModel> bikes = ebikeService.getAllEBikeByCustomer(user.getUserId()).stream()
                .map(ebike -> new EBikeViewModel(ebike.getEbikeId(),ebike.getChassisNumber(), ebike.getTestReports())).toList();

        // Store the last test reports in a map (Ebike ID → Last TestReport)
        Map<Long, TestReportViewModel> lastTestReports = new HashMap<>();
        for (EBikeViewModel bike : bikes) {
            ebikeService.getLastTestReportFromEbike(bike.ebikeId())
                    .ifPresent(testReport -> lastTestReports.put(bike.ebikeId(), new TestReportViewModel(testReport.getReportId(), testReport.getTechnician(), testReport.getTotalScore(), testReport.getDate(), testReport.getWorkShop())));
        }

        model.addAttribute("customer", customer.firstName() + " " + customer.lastName());
        model.addAttribute("pages", "bikes");
        model.addAttribute("bikes", bikes);
        model.addAttribute("lastTestReports", lastTestReports);

        return "/customer/bikes";
    }

    @GetMapping("/profile")
    public String getProfile(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        Customer customer = customerService.getCustomerById(user.getUserId()).orElseThrow(() -> new RuntimeException("Customer not found"));
        model.addAttribute("customerName", customer.getFirstName() + " " + customer.getLastName());
        model.addAttribute("customer", customer);
        model.addAttribute("pages", "profile");

        return "/customer/profile";
    }
}
