package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.ChartDataViewModel;
import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.security.UserDetailsImpl;
import be.kdg.evalebike.services.BikeEvaluationService;
import be.kdg.evalebike.services.ComponentService;
import be.kdg.evalebike.services.EBikeService;
import be.kdg.evalebike.services.TestReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/evaluation")
public class BikeEvalController {
    private static final Logger log = LoggerFactory.getLogger(BikeEvalController.class);
    private final BikeEvaluationService bikeEvalService;
    private final TestReportService testReportService;
    private final EBikeService ebikeService;
    private final ComponentService componentService;

    public BikeEvalController(BikeEvaluationService bikeEvalService, TestReportService testReportService, EBikeService ebikeService, ComponentService componentService) {
        this.bikeEvalService = bikeEvalService;
        this.testReportService = testReportService;
        this.ebikeService = ebikeService;
        this.componentService = componentService;
    }


    @GetMapping("/2")
    private String getGraphs(@AuthenticationPrincipal UserDetailsImpl user, @RequestParam Long eBikeId, @RequestParam Long testReportId, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        TestReport testReport = testReportService.getTestReport(testReportId);
        List<BikeEvaluation> evals = bikeEvalService.getBikeEvalByTestReport(testReport);
        List<ChartDataViewModel> chartData = bikeEvalService.generateChart(evals);

        List<String> measurementTypes = List.of(
                "batteryVoltage",
                "batteryCurrent",
                "batteryCapacity",
                "batteryTemperatureCelsius",
                "enginePowerWatt",
                "wheelPowerWatt",
                "bikeWheelSpeedKmh",
                "torqueCrankNm",
                "bikeWheelSpeedKmh",
                "cadenceRpm",
                "engineRpm",
                "enginePowerWatt",
                "wheelPowerWatt",
                "rollTorque",
                "loadCellN",
                "rolHz",
                "horizontalInclination" ,
                "verticalInclination",
                "loadPower"
        );

        model.addAttribute("eBikeId", eBikeId);
        model.addAttribute("testReportId", testReportId);
        model.addAttribute("bikeEval", Map.of(
                "testResults", chartData,
                "measurementTypes", measurementTypes
        ));
        model.addAttribute("pages", "test");
        model.addAttribute("role", user.getRole().toString());
        log.debug(user.getRole().toString());

        return "bikeEval/graphs";
    }

    @GetMapping("/1")
    private String getReport(@AuthenticationPrincipal UserDetailsImpl user, @RequestParam Long eBikeId, @RequestParam Long testReportId, Model model) {
        if (user == null) {
            return "redirect:/login";
        }
        var eBike = ebikeService.getEbikebyIdWithEBikeModel(eBikeId);
        var testReport = testReportService.getTestReportWithTestAndComponents(testReportId);
        List<BikeEvaluation> bikeEval = bikeEvalService.getBikeEvalByTestReport(testReport);
        var test = testReport.getTest();
        var visualInspectionComponents = componentService.createMapOfVIComponents(test.getComponents());
        var functionalPerformanceComponents = componentService.createMapOfFPComponents(test.getComponents());

        // The calculated values to be added to model
        Map<String,Double> maxEnginePower = bikeEvalService.getMaxEnginePower(bikeEval, eBike.getEbikeModel().getEnginePowerMax());
        Double continuousLoad = bikeEvalService.getContinuousLoad(bikeEval);
        Double temperatureIncrease = bikeEvalService.getTemperatureIncrease(bikeEval);
        Map<String,String> healthBearings = bikeEvalService.getHealthBearings(bikeEval, eBike.getEbikeModel());
        // calculated values for model
        model.addAttribute("maxEnginePower", maxEnginePower);

        model.addAttribute("continuousLoad", continuousLoad);
        model.addAttribute("temperatureIncrease", temperatureIncrease);

        model.addAttribute("healthBearings", healthBearings);

        // rest of values

        model.addAttribute("eBike", eBike);
        model.addAttribute("testReport", testReport);
        model.addAttribute("test", test);
        model.addAttribute("vIComponents", visualInspectionComponents);
        model.addAttribute("fCComponents", functionalPerformanceComponents);
        model.addAttribute("role", user.getRole().toString());
        return "bikeEval/report";
    }
}
