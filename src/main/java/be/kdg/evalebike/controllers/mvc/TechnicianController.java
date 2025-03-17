package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.services.EBikeService;
import be.kdg.evalebike.services.TechnicianService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/technician")
public class TechnicianController {
    private final TechnicianService technicianService;
    private final EBikeService eBikeService;

    public TechnicianController(TechnicianService technicianService, EBikeService eBikeService) {
        this.technicianService = technicianService;
        this.eBikeService = eBikeService;
    }

    @GetMapping("/customer")
    public String customerDetails(Model model) {
        Technician technician = technicianService.getTechnicianById(1L).orElse(new Technician());
        model.addAttribute("Technician", technician);
        return "/technician/addCustomer";
    }

    @GetMapping("/viewCustomer")
    public String viewCustomers(Model model) {
        return "/technician/yourCustomer";
    }

    @GetMapping("/addEbike")
    public String showAddEbikeForm(Model model) {
        //TODO: FETCH CUSTOMERS
        return "technician/addEbike";
    }

    // Handle the form submission to add an Ebike
    @PostMapping("/addEbike")
    public String addEbike(@RequestParam String brand,
                           @RequestParam String type) {

        // Create a new Ebike object
        Ebike newEbike = new Ebike();
        // TODO: BRAND AND TYPE ON DOMAIN???
//        newEbike.setBrand(brand);
//        newEbike.setType(type);

        eBikeService.createEbike(newEbike);

        // Redirect to the list of bikes
        return "redirect:/technician/bikes";
    }

    @GetMapping("/bikes")
    public String getAllEBike(@RequestParam(defaultValue = "1") int page, Model model) {
        List<Ebike> bikes = eBikeService.getAllEbikes();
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
}