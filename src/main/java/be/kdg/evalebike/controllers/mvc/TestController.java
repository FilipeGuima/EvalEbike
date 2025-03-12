package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.TestReportViewModel;
import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.services.TestReportService;
import be.kdg.evalebike.services.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/test")
public class TestController {
    private final TestReportService testReportService;

    public TestController(TestReportService testReportService) {
        this.testReportService = testReportService;
    }

    @GetMapping("/pre-check")
    public String getPreTestCheck(Model model) {
        Long loggedInTechnicianId = 1L;
        Long loggedInWorkshopId = 1L;

        TestReportViewModel testReport = new TestReportViewModel();
        testReport.setTechnicianId(loggedInTechnicianId);
        testReport.setWorkShopId(loggedInWorkshopId);
        testReport.setDate(LocalDate.now());

        model.addAttribute("newTest", testReport);
        return "technician/preTestCheck";
    }

    @PostMapping("/submit-pretest")
    public String submitPreTest(
            @Valid @ModelAttribute("newTest") TestReportViewModel testReport,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("error", "Please fill all required fields correctly.");
            return "technician/preTestCheck";
        }

        testReportService.addTestReport(new TestReport(testReport.getEbikeId(), testReport.getPreTest(), testReport.getTestBenchId(), testReport.getTechnicianId(),testReport.getDate(),testReport.getWorkShopId()));

        // Redirect to testing page
        return "redirect:/test/testing";
    }
}
