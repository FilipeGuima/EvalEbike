package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.api.dtos.PreTestDto;
import be.kdg.evalebike.controllers.mvc.viewmodels.TestViewModel;
import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.*;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/test")
public class TestController {
    private final Logger logger = LoggerFactory.getLogger(TestController.class);
    private final TestService testService;
    private final EBikeService eBikeService;
    private final TestBenchService testBenchService;
    private final TechnicianService technicianService;
    private final TestReportService testReportService;
    private final ComponentService componentService;

    public TestController(TestService testService, EBikeService eBikeService, TestBenchService testBenchService, TechnicianService technicianService, TestReportService testReportService, ComponentService componentService) {
        this.testService = testService;
        this.eBikeService = eBikeService;
        this.testBenchService = testBenchService;
        this.technicianService = technicianService;
        this.testReportService = testReportService;
        this.componentService = componentService;
    }

    @GetMapping("/pre-check")
    public String getPreTestCheck(@AuthenticationPrincipal UserDetailsImpl user, Model model ) {
        if (user == null) {
            return "redirect:/login";
        }
        Optional<Technician> technician = technicianService.getTechnicianById(user.getUserId());
        TestViewModel test = technician.map(tech -> {
                    TestViewModel testViewModel = new TestViewModel();
                    testViewModel.setWorkshopId(tech.getWorkshop().getWorkshopId());
                    return testViewModel;
                })
                .orElse(new TestViewModel());

        Long workshopId = technician.get().getWorkshop().getWorkshopId();
        List<TestBench> testBenches = testBenchService.getNotActiveTestBenchesByWorkshopIds(List.of(workshopId));
        model.addAttribute("testBenches", testBenches);

        test.setDate(LocalDate.now());
        test.setStatus(TestStatus.NOT_STARTED);


        model.addAttribute("pages", "test");
        model.addAttribute("newTest", test);
        return "technician/preTestCheck";
    }

    @PostMapping("/pre-check")
    public String submitPreTest(
            @Valid @ModelAttribute("newTest") TestViewModel testvm,
            BindingResult result,
            Model model,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {


        if (result.hasErrors()) {
            model.addAttribute("error", "Please fill all required fields correctly.");
            return "technician/preTestCheck";
        }

        Optional<Ebike> ebike = eBikeService.getEbike(testvm.getEbikeId());
        Optional<TestBench> testBench = testBenchService.getBenchById(testvm.getSerialId());
        var tech = technicianService.getTechnicianById(userDetails.getUserId());

        logger.info("Ebike Optional: {}", ebike);
        logger.info("TestBench Optional: {}", testBench);

        if (ebike.isEmpty() || testBench.isEmpty() || tech.isEmpty()) {
            model.addAttribute("error", "One or more required entities are missing.");
            logger.info("ERROR!!");
            return "technician/preTestCheck";
        }

        var test = testService.addTest(new Test(
                ebike.get(),
                true,
                testBench.get(),
                LocalDate.now(),
                TestStatus.NOT_STARTED,
                tech.get()
        ));
        return "redirect:/test/inspection?eBikeId=" + ebike.get().getEbikeId() + "&testId=" + test.getTestID();
//        return "redirect:/test?eBikeId=" + ebike.get().getEbikeId() + "&testId=" + test.getTestID();
    }

    @GetMapping("/inspection")
    public String getVisualInspection(@RequestParam Long eBikeId, @RequestParam Long testId, Model model){
        Components components = new Components();

        model.addAttribute("testId", testId);
        model.addAttribute("eBikeId", eBikeId);
        model.addAttribute("components", components);
        return "technician/visualInspection";
    }

    @PostMapping("/inspection")
    public String submitInspection(@ModelAttribute("components")Components components, @RequestParam Long eBikeId, @RequestParam Long testId){
        Components savedComponents = componentService.add(components);

        Test test = testService.getTestById(testId);
        test.setComponents(savedComponents);
        testService.addTest(test);

        return "redirect:/test?eBikeId=" + eBikeId + "&testId=" + test.getTestID();
    }

    @GetMapping()
    public String getTest(@RequestParam Long eBikeId, @RequestParam Long testId,  Model model) {
        Test test = testService.getTest(testId);
        PreTestDto preTestDto = new PreTestDto(test.getTestID(), test.geteBike().getEbikeId());
        model.addAttribute("preTestDto", preTestDto);
        model.addAttribute("eBikeId", eBikeId);
        return "technician/testing";
    }



}
