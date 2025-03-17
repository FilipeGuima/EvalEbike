package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.services.CustomerService;
import be.kdg.evalebike.services.EBikeService;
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
    public String getBikes(Model model) {
        Customer customer = customerService.getCustomerById(4L).orElseThrow(() -> new RuntimeException("Customer not found"));
        List<Ebike> bikes = ebikeService.getAllEBikeByCustomer(4L);

        // Store the last test reports in a map (Ebike ID → Last TestReport)
        Map<Long, TestReport> lastTestReports = new HashMap<>();
        for (Ebike bike : bikes) {
            ebikeService.getLastTestReportFromEbike(bike.getEbikeId())
                    .ifPresent(testReport -> lastTestReports.put(bike.getEbikeId(), testReport));
        }

        model.addAttribute("customer", customer);
        model.addAttribute("pages", "bikes");
        model.addAttribute("bikes", bikes);
        model.addAttribute("lastTestReports", lastTestReports);

        return "/customer/bikes";
    }

    @GetMapping("/profile")
    public String getProfile(Model model) {
        Customer customer = customerService.getCustomerById(4L).get();
        model.addAttribute("customer", customer);
        model.addAttribute("pages", "profile");

        return "/customer/profile";
    }
}
