package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.services.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/technician")
public class TechniciansController {
    private final CustomerService customerService;

    public TechniciansController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("{customerName}")
    public ResponseEntity<Customer> getCustomerByName(@PathVariable("customerName") String nameSearch) {
        return customerService.getCustomersByName(nameSearch)
                .map(user -> new)

    }
}
