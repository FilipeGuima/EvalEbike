package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.services.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/customer")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public String getBikes(Model model) {
        Customer customer = customerService.getCustomerById(4L).get();
        model.addAttribute("customer", customer);
        model.addAttribute("pages", "bikes");

        model.addAttribute("bikes", customerService.getBikesFromACustomer(customer.getUserId()));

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
