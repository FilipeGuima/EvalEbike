package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.api.dtos.CustomerBikeDTO;
import be.kdg.evalebike.controllers.api.dtos.CustomerDisplayDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeCustomerIdDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeIdDto;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/technician")
public class TechnicianController {
    private final TechnicianService technicianService;
    private final EBikeService eBikeService;
    private final CustomerService customerService;
    private final EBikeModelService ebikeModelService;

    public TechnicianController(TechnicianService technicianService, EBikeService eBikeService,
                                CustomerService customerService, EBikeModelService ebikeModelService, TestService testService) {
        this.technicianService = technicianService;
        this.eBikeService = eBikeService;
        this.customerService = customerService;
        this.ebikeModelService = ebikeModelService;
    }

    @GetMapping("/customer")
    public String customerDetails(Model model) {
        Technician technician = technicianService.getTechnicianById(1L).orElse(new Technician());
        model.addAttribute("Technician", technician);
        model.addAttribute("pages", "customers");
        return "/technician/addCustomer";
    }

    @PostMapping("/customer")
    public String addCustomer(@RequestParam String firstName,
                              @RequestParam String lastName,
                              @RequestParam String email,
                              @RequestParam String phone,
                              @RequestParam String address) {

        Customer customer = new Customer();
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
        customer.setAuthorized(true);

        customerService.createCustomer(customer);

        return "redirect:/technician/viewCustomer";
    }

    @GetMapping("/viewCustomer")
    public String viewCustomers(Model model, @AuthenticationPrincipal UserDetailsImpl user) {
        List<CustomerDisplayDto> customers = customerService.findAllCustomersById(user.getUserId());
        model.addAttribute("customers", customers);
        model.addAttribute("pages", "customers");
        model.addAttribute("role", "technician");
        return "/technician/yourCustomer";
    }

    @GetMapping("/addBikes")
    public String showAddEbikeForm(Model model) {
        List<Customer> customers = customerService.getAllCustomers();
        List<String> bikeTypes = ebikeModelService.getAllBikeTypes();
        List<EbikeModel> bikeBrands = ebikeModelService.getAllEbikeModels();

        model.addAttribute("customers", customers);
        model.addAttribute("bikeTypes", bikeTypes);
        model.addAttribute("bikeBrands", bikeBrands);
        model.addAttribute("bike", new Ebike());
        return "technician/addBikes";
    }

    @GetMapping("/types/{brandId}")
    @ResponseBody
    public List<String> getTypesByBrand(@PathVariable Long brandId) {
        return ebikeModelService.getTypesByBrand(brandId);
    }

    @PostMapping("/addBikes")
    public String addBike(@RequestParam Long brandId,
                          @RequestParam Long customerId,
                          @RequestParam(required = false) String chassisNumber,
                          @RequestParam(required = false) String registrationDate) {

        EbikeModel model = ebikeModelService.getEbikeModelById(brandId);

        Optional<Customer> optionalCustomer = customerService.getCustomerById(customerId);

        // Check if customer is present
        if (optionalCustomer.isEmpty()) {
            return "redirect:/error";
        }

        Customer customer = optionalCustomer.get();

        Ebike ebike = new Ebike();
        ebike.setEbikeModel(model);
        ebike.setCustomer(customer);
        ebike.setChassisNumber(chassisNumber);

        if (registrationDate != null && !registrationDate.isEmpty()) {
            ebike.setRegistrationDate(LocalDate.parse(registrationDate));
        } else {
            ebike.setRegistrationDate(null);
        }

        eBikeService.createEBike(ebike);

        return "redirect:/technician/bikes";
    }

    @GetMapping("/bikes")
    public String getAllEBike(@RequestParam(defaultValue = "1") int page, Model model) {
        List<Ebike> bikes = eBikeService.getAllEBikesWithEBikeModelAndTests();
        int pageSize = 10; // bikes per page

        if (bikes.isEmpty()) {
            model.addAttribute("currentPage", 1);
            model.addAttribute("totalPages", 1);
            model.addAttribute("bikes", bikes);
            return "technician/bikes";
        }

        long totalBikes = bikes.size();
        int totalPages = (int) Math.ceil((double) totalBikes / pageSize);

        if (page < 1) page = 1;
        if (page > totalPages) page = totalPages;

        int fromIndex = (page - 1) * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, bikes.size());

        List<Ebike> paginatedBikes = bikes.subList(fromIndex, toIndex);

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("bikes", paginatedBikes);
        model.addAttribute("pages", "bikes");
        return "technician/bikes";
    }


    @GetMapping("/profile")
    public String getProfile(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        Technician technician = technicianService.getTechnicianById(user.getUserId()).orElseThrow(() -> new RuntimeException("Technician not found"));
        model.addAttribute("technician", technician);
        model.addAttribute("pages", "profile");

        return "/technician/profile";
    }

    @GetMapping("/customerProfile")
    public String getCustomerProfile(@RequestParam Long userId,
                                     @AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("headerRole", "technician");

        List<EbikeCustomerIdDto> ebikes = eBikeService.getEbikeByCustomerId(userId);
        List <CustomerBikeDTO> customer = customerService .getCustomerWithEbikesByIdByCustomer(userId);

        if (customer != null && !customer.isEmpty()) {
            model.addAttribute("customer", customer.getFirst());
            // model.addAttribute("allCustomerBikeData", customerBikeList);
        } else {
            model.addAttribute("customer", null); // Or an empty CustomerBikeDTO
        }

        model.addAttribute("pages", "user-profile-customer");
        model.addAttribute("ebikes", ebikes);

        return "/technician/technicianUserProfile";
    }
}