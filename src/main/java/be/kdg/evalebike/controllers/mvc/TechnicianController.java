package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.CustomerService;
import be.kdg.evalebike.services.EBikeService;
import be.kdg.evalebike.services.EBikeModelService;
import be.kdg.evalebike.services.TechnicianService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;

@Controller
@RequestMapping("/technician")
public class TechnicianController {
    private final TechnicianService technicianService;
    private final EBikeService eBikeService;
    private final CustomerService customerService;
    private final EBikeModelService ebikeModelService;

    public TechnicianController(TechnicianService technicianService, EBikeService eBikeService,
                                CustomerService customerService, EBikeModelService ebikeModelService) {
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

        customerService.createCustomer(customer);

        return "redirect:/technician/viewCustomer";
    }

    @GetMapping("/viewCustomer")
    public String viewCustomers(Model model) {
        List<Customer> customers = customerService.getAllCustomers();
        model.addAttribute("customers", customers);
        model.addAttribute("pages", "customers");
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

    @GetMapping("/addBikeModel")
    public String showAddBikeModel(@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }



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
                          @RequestParam(required = false) String chassisNumber,
                          @RequestParam(required = false) String productionDate) {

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

        if (productionDate != null && !productionDate.isEmpty()) {
            ebike.setProductionDate(LocalDate.parse(productionDate));
        } else {
            ebike.setProductionDate(null);
        }

        eBikeService.createEBike(ebike);

        return "redirect:/technician/bikes";
    }

    @GetMapping("/bikes")
    public String getAllEBike(@RequestParam(defaultValue = "1") int page,@AuthenticationPrincipal UserDetailsImpl user, Model model) {
        if (user == null) {
            return "redirect:/login";
        }

        List<Ebike> bikes = eBikeService.getAllEBikesWithEBikeModel();
        Map<Long, Test> latestTests = new HashMap<>();

        for (Ebike bike : bikes) {
            if (bike.getTests() != null && !bike.getTests().isEmpty()) {
                List<Test> sortedTests = new ArrayList<>(bike.getTests());
                sortedTests.sort(Comparator.comparing(Test::getDate).reversed());
                latestTests.put(bike.getEbikeId(), sortedTests.get(0));
            }
        }


        int pageSize = 10;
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
        model.addAttribute("latestTests", latestTests);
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

    @PostMapping("/addBikeModel")
    public String addBikeModel(@RequestParam String model,
                               @RequestParam String brand,
                               @RequestParam String motorType,
                               @RequestParam String bikeSize,
                               @RequestParam String gear,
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
        ebikeModel.setGear(gear);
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