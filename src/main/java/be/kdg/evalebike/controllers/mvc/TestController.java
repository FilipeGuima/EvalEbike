package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.api.dtos.NewTestReportDto;
import be.kdg.evalebike.services.TestReportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/test")
public class TestController {
    private final TestReportService testReportService;


    public TestController(TestReportService testReportService) {
        this.testReportService = testReportService;
    }

    @GetMapping("/pre-check")
    public String getPreTestCheck(Model model) {
        model.addAttribute("newTest", new NewTestReportDto());
        return "technician/preTestCheck";
    }
}
