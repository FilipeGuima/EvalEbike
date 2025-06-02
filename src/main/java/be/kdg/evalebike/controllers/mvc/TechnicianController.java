package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.NewUserViewModel;
import be.kdg.evalebike.controllers.api.dtos.CustomerBikeDTO;
import be.kdg.evalebike.controllers.api.dtos.CustomerDisplayDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeCustomerIdDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeIdDto;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.CustomerService;
import be.kdg.evalebike.services.EBikeService;
import be.kdg.evalebike.services.EBikeModelService;
import be.kdg.evalebike.services.TechnicianService;
import be.kdg.evalebike.services.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.*;

@Controller
@RequestMapping("/technician")
public class TechnicianController {
    private final TechnicianService technicianService;
    private final EBikeService eBikeService;
    private final CustomerService customerService;
    private final EBikeModelService ebikeModelService;
    private final UserService userService;

    public TechnicianController(TechnicianService technicianService, EBikeService eBikeService,
                                CustomerService customerService, EBikeModelService ebikeModelService, UserService userService) {
        this.technicianService = technicianService;
        this.eBikeService = eBikeService;
        this.customerService = customerService;
        this.ebikeModelService = ebikeModelService;
        this.userService = userService;
    }

    @GetMapping("/customer")
    public String customerDetails(Model model, @AuthenticationPrincipal UserDetailsImpl user) {
        Technician technician = technicianService.getTechnicianById(user.getUserId()).orElse(new Technician());
        model.addAttribute("Technician", technician);
        model.addAttribute("pages", "customers");
        return "technician/addCustomer";
    }

    @PostMapping("/customer")
    public String addCustomer(@RequestParam String firstName,
                              @RequestParam String lastName,
                              @RequestParam String email,
                              @RequestParam String phone,
                              @RequestParam String address,
                              RedirectAttributes redirectAttributes
                              ) {

        Customer customer = new Customer();

        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
        customer.setAuthorized(true);
        customer.setPassword(firstName + "_" + "123");

        customerService.createCustomer(customer,Role.USER);

        redirectAttributes.addFlashAttribute("successMessage",
                "Customer '" + customer.getFirstName() + " " + customer.getLastName() + "' has been created successfully!" +
                        " They will appear in this list once an initial test has been recorded."
);
        return "redirect:/technician/viewCustomer";
    }

    @GetMapping("/viewCustomer")
    public String viewCustomers(Model model, @AuthenticationPrincipal UserDetailsImpl user) {
        Technician technician = technicianService.getTechnicianById(user.getUserId()).orElseThrow();

        List<CustomerDisplayDto> customers = customerService.findAllCustomersById(technician.getWorkshop().getWorkshopId());
        model.addAttribute("customers", customers);
        model.addAttribute("pages", "customers");
        model.addAttribute("role", "technician");
        return "technician/yourCustomer";
    }

    @GetMapping("/addBikes")
    public String showAddEbikeForm(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        List<Customer> customers = customerService.getAllCustomers();
        List<String> bikeTypes = ebikeModelService.getAllBikeTypes();
        List<EbikeModel> bikeBrands = ebikeModelService.getAllEbikeModels();

        model.addAttribute("customers", customers);
        model.addAttribute("bikeTypes", bikeTypes);
        model.addAttribute("bikeBrands", bikeBrands);
        model.addAttribute("bike", new Ebike());
        return "technician/addBikes";
    }

    @GetMapping("/addBikeModel")
    public String showAddBikeModel(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("pages", "addBikeModel");


        return "technician/addBikeModel";
    }

    @GetMapping("/types/{brandId}")
    @ResponseBody
    public List<String> getTypesByBrand(@PathVariable Long brandId) {
        return ebikeModelService.getTypesByBrand(brandId);
    }

    @PostMapping("/addBikes")
    public String addBike(@RequestParam Long brandId,
                          @RequestParam Long customerId,
                          @RequestParam String chassisNumber,
                          @RequestParam String registrationDate) {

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
    public String getAllEBikes(@RequestParam(defaultValue = "1") int page, @AuthenticationPrincipal UserDetailsImpl user, Model model) {

        if (user == null) {
            return "redirect:/login";
        }
        Technician technician = technicianService.getTechnicianById(user.getUserId()).orElseThrow();

        int pageSize = 10;
        Map<String, Object> bikeData = eBikeService.getPaginatedBikesWithLatestTests(technician.getWorkshop().getWorkshopId(), page, pageSize);

        model.addAttribute("bikes", bikeData.get("bikes"));
        model.addAttribute("latestTests", bikeData.get("latestTests"));
        model.addAttribute("currentPage", bikeData.get("currentPage"));
        model.addAttribute("totalPages", bikeData.get("totalPages"));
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

        return "technician/profile";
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

        return "technician/technicianUserProfile";
    }

    @PostMapping("/addBikeModel")
    public String addBikeModel(@RequestParam String model,
                               @RequestParam String brand,
                               @RequestParam String motorType,
                               @RequestParam String bikeSize,
                               @RequestParam String gearType,
                               @RequestParam int mileage,
                               @RequestParam String powerTrain,
                               @RequestParam int batteryCapacity,
                               @RequestParam int batteryMaxSupport,
                               @RequestParam int enginePowerMax,
                               @RequestParam int enginePowerNominal,
                               @RequestParam int motorTorque) {

        EbikeModel ebikeModel = new EbikeModel();
        ebikeModel.setModel(model);
        ebikeModel.setBrand(brand);
        ebikeModel.setMotorType(motorType);
        ebikeModel.setBikeSize(bikeSize);
        ebikeModel.setGearType(gearType);
        ebikeModel.setMileage(mileage);
        ebikeModel.setPowerTrain(powerTrain);
        ebikeModel.setBatteryCapacity(batteryCapacity);
        ebikeModel.setBatteryMaxSupport(batteryMaxSupport);
        ebikeModel.setEnginePowerMax(enginePowerMax);
        ebikeModel.setEnginePowerNominal(enginePowerNominal);
        ebikeModel.setMotorTorque(motorTorque);

        ebikeModelService.createEbikeModel(ebikeModel);

        return "redirect:/technician/bikes";
    }


}