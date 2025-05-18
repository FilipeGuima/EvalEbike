package be.kdg.evalebike.controllers.mvc.viewmodels;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.time.LocalDateTime;

@Controller
public class ReportController {

    //TODO: FIX URL
    @GetMapping("/reports/{testId}")
    public String showReport(@PathVariable Long testId, Model model) {
        var report = new BicycleReportViewModel( //TODO: GET INFORMATION DYNAMICALLY
                testId,
                1L,
                LocalDateTime.now(),
                "Completed",
                "Good - 85%",
                "Optimal"
        );

        model.addAttribute("report", report);
        model.addAttribute("pages", "Reports");
        model.addAttribute("admin", true);
        model.addAttribute("numberBenches", 0);
        model.addAttribute("numberActiveBenches", 0);

        return "report";
    }
}