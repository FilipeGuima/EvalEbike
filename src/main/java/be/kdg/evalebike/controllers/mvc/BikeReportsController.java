package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.services.EBikeService;
import be.kdg.evalebike.services.TestService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Optional;

@Controller
public class BikeReportsController {
    private final TestService testService;
    private final EBikeService eBikeService;

    public BikeReportsController(TestService testService, EBikeService eBikeService) {
        this.testService = testService;
        this.eBikeService = eBikeService;
    }


    @GetMapping("/bikes/{bikeId}/reports")
    public String listBikeReports(@PathVariable Long bikeId, Model model) {
        Optional<Ebike> ebikeOptional = eBikeService.getEbikeById(bikeId);
        if (ebikeOptional.isEmpty()) {

            return "redirect:/errorPage";
        }
        Ebike bike = ebikeOptional.get();


        List<TestReport> reports = testService.getTestsByBikeId(bikeId);

        model.addAttribute("bike", bike);
        model.addAttribute("reports", reports);

        return "qrcode/bikes_report_list";
    }
}