package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.TestViewModel;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.services.EBikeService;
import be.kdg.evalebike.services.TechnicianService;
import be.kdg.evalebike.services.TestBenchService;
import be.kdg.evalebike.services.TestService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/test")
public class TestController {
    private static final Logger logger = LoggerFactory.getLogger(TestController.class);
    private final TestService testService;
    private final EBikeService eBikeService;
    private final TestBenchService testBenchService;
    private final TechnicianService technicianService;

    public TestController(TestService testService, EBikeService eBikeService, TestBenchService testBenchService, TechnicianService technicianService) {
        this.testService = testService;
        this.eBikeService = eBikeService;
        this.testBenchService = testBenchService;
        this.technicianService = technicianService;
    }

    @GetMapping("/pre-check")
    public String getPreTestCheck(Model model) {
        Long loggedInTechnicianId = 6L;
        long bench = 1L;

        TestViewModel test = new TestViewModel();
        test.setTestBenchId(bench);
        test.setDate(LocalDate.now());
        test.setStatus(TestStatus.IN_PROCESS);


        model.addAttribute("newTest", test);
        return "technician/preTestCheck";
    }

    @PostMapping("/pre-check")
    public String submitPreTest(
            @Valid @ModelAttribute("newTest") TestViewModel testvm,
            BindingResult result,
            Model model) {


        if (result.hasErrors()) {
            model.addAttribute("error", "Please fill all required fields correctly.");
            return "technician/preTestCheck";
        }

        // Retrieve Optional values
        Optional<Ebike> ebike = eBikeService.getEbike(testvm.getEbikeId());
        Optional<TestBench> testBench = testBenchService.getBenchById(testvm.getTestBenchId());
//        Optional<Technician> technician = technicianService.getTechnicianById(testvm.getTechnicianId());

        logger.info("Ebike Optional: {}", ebike);
        logger.info("TestBench Optional: {}", testBench);
//        logger.info("Tech Optional: {}", technician);

        // Check if any Optional is empty
        if (ebike.isEmpty() || testBench.isEmpty()) {
            model.addAttribute("error", "One or more required entities are missing.");
            logger.info("ERROR!!");
            return "technician/preTestCheck";  // Redirect or show an error view
        }


        // All entities are present, proceed with adding the test
        testService.addTest(new Test(
                ebike.get(),
                true,
                testBench.get(),
                LocalDate.now(),
                TestStatus.IN_PROCESS
        ));

        return "redirect:/test";
    }


    @GetMapping
    public String getTest(Model model) {
        return "technician/testing";
    }
}
