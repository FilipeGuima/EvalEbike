package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.CustomerSearchDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeDto;
import be.kdg.evalebike.services.CustomerService;
import be.kdg.evalebike.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customer")
public class CustomersController {
    private static final Logger log = LoggerFactory.getLogger(CustomersController.class);
    private final CustomerService customerService;
    private final UserService userService;

    public CustomersController(CustomerService customerService, UserService userService) {
        this.customerService = customerService;
        this.userService = userService;
    }

    @GetMapping("/{customerName}")
    public ResponseEntity<List<CustomerSearchDto>> getCustomerByName(@PathVariable("customerName") String nameSearch) {
        return customerService.getCustomersByName(nameSearch)
                .map(customerList -> {
                    List<CustomerSearchDto> customerDtos = customerList.stream()
                            .map(customer -> new CustomerSearchDto(
                                    customer.getFirstName(),
                                    customer.getLastName(),
                                    customer.getEbikes().stream()
                                            .map(ebike -> new EbikeDto(ebike.getEbikeId(), ebike.getEbikeModel().getBrand(), ebike.getEbikeModel().getModel()))
                                            .collect(Collectors.toList())))
                            .collect(Collectors.toList());
                    return ResponseEntity.ok(customerDtos);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


}
