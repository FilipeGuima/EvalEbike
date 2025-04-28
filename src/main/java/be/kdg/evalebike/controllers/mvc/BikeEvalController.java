package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.ChartDataViewModel;
import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.services.BikeEvaluationService;
import be.kdg.evalebike.services.TestReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/evaluation")
public class BikeEvalController {
    private static final Logger log = LoggerFactory.getLogger(BikeEvalController.class);
    private final BikeEvaluationService bikeEvalService;
    private final TestReportService testReportService;

    public BikeEvalController(BikeEvaluationService bikeEvalService, TestReportService testReportService) {
        this.bikeEvalService = bikeEvalService;
        this.testReportService = testReportService;
    }


    @GetMapping("/{testReportId}/2")
    private String getGraphs(@PathVariable Long testReportId, Model model) {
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

        model.addAttribute("bikeEval", Map.of(
                "testResults", chartData,
                "measurementTypes", measurementTypes
        ));
        model.addAttribute("pages", "test");

        return "bikeEval/graphs";
    }

    @GetMapping("/{testReportId}/1")
    private String getReport(@PathVariable Long testReportId, Model model) {
        return "bikeEval/report";
    }
}
