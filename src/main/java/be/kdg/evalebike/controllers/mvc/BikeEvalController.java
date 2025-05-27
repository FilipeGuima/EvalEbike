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
import java.util.stream.Collectors;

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


    @GetMapping("/graph")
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

        List<String> readableLabels = measurementTypes.stream()
                .map(bikeEvalService::camelCaseToReadable)
                .toList();

        model.addAttribute("eBikeId", eBikeId);
        model.addAttribute("testReportId", testReportId);
        model.addAttribute("bikeEval", Map.of(
                "testResults", chartData,
                "measurementTypes", measurementTypes,
                "readableLabels", readableLabels
        ));
        model.addAttribute("pages", "test");
        model.addAttribute("role", user.getRole().toString());
        log.debug(user.getRole().toString());

        return "bikeEval/graphs";
    }

    @GetMapping("/report")
    private String getReport(@AuthenticationPrincipal UserDetailsImpl user, @RequestParam Long eBikeId, @RequestParam Long testReportId, Model model) {
        if (user == null) return "redirect:/login";

        var eBike = ebikeService.getEbikebyIdWithEBikeModel(eBikeId);
        var testReport = testReportService.getTestReportWithTestAndComponents(testReportId);
        var bikeEval = bikeEvalService.getBikeEvalByTestReport(testReport);
        var test = testReport.getTest();

        var visualInspectionComponents = componentService.createMapOfVIComponents(test.getComponents());
        var functionalPerformanceComponents = componentService.createMapOfFPComponents(test.getComponents());

        var evaluationReport = bikeEvalService.getEvaluationReport(bikeEval, eBike.getEbikeModel());

        model.addAttribute("evaluationReport", evaluationReport);
        model.addAttribute("eBike", eBike);
        model.addAttribute("testReport", testReport);
        model.addAttribute("test", test);
        model.addAttribute("vIComponents", visualInspectionComponents);
        model.addAttribute("fCComponents", functionalPerformanceComponents);
        model.addAttribute("role", user.getRole().toString());

        return "bikeEval/report";
    }


    @GetMapping("/comparison/select")
    public String getComparisonSelection(@AuthenticationPrincipal UserDetailsImpl user,@RequestParam Long eBikeId, @RequestParam Long testReportId, Model model) {
        var eBike = ebikeService.getEbikebyIdWithEBikeModel(eBikeId);
        var testReport = testReportService.getTestReportWithTestAndComponents(testReportId);

        model.addAttribute("eBike",eBike);
        model.addAttribute("testReport", testReport);
        model.addAttribute("role", user.getRole().toString());

        return "bikeEval/comparisonSelection";
    }

    @GetMapping("/comparison/report")
    public String getComparisonReport(@AuthenticationPrincipal UserDetailsImpl user,
                                @RequestParam Long eBikeId1,
                                @RequestParam Long testReportId1,
                                @RequestParam Long eBikeId2,
                                @RequestParam Long testReportId2,
                                Model model) {
        var testReport1 = testReportService.getTestReportWithTestAndComponents(testReportId1);
        var eBike1 = ebikeService.getEbikebyIdWithEBikeModel(eBikeId1);
        var visualInspectionComponents1 = componentService.createMapOfVIComponents(testReport1.getTest().getComponents());
        var functionalPerformanceComponents1 = componentService.createMapOfFPComponents(testReport1.getTest().getComponents());
        var bikeEval1 = bikeEvalService.getBikeEvalByTestReport(testReport1);
        var evaluationReport1 = bikeEvalService.getEvaluationReport(bikeEval1, eBike1.getEbikeModel());

        var testReport2 = testReportService.getTestReportWithTestAndComponents(testReportId2);
        var eBike2 = ebikeService.getEbikebyIdWithEBikeModel(eBikeId2);
        var visualInspectionComponents2 = componentService.createMapOfVIComponents(testReport2.getTest().getComponents());
        var functionalPerformanceComponents2 = componentService.createMapOfFPComponents(testReport2.getTest().getComponents());
        var bikeEval2 = bikeEvalService.getBikeEvalByTestReport(testReport2);
        var evaluationReport2 = bikeEvalService.getEvaluationReport(bikeEval2, eBike2.getEbikeModel());

        model.addAttribute("report1", testReport1);
        model.addAttribute("report2", testReport2);
        model.addAttribute("eBike1", eBike1);
        model.addAttribute("eBike2", eBike2);
        model.addAttribute("visualInspectionComponents1", visualInspectionComponents1);
        model.addAttribute("visualInspectionComponents2", visualInspectionComponents2);
        model.addAttribute("functionalPerformanceComponents1", functionalPerformanceComponents1);
        model.addAttribute("functionalPerformanceComponents2", functionalPerformanceComponents2);
        model.addAttribute("evaluationReport1", evaluationReport1);
        model.addAttribute("evaluationReport2", evaluationReport2);
        model.addAttribute("role", user.getRole().toString());
        return "bikeEval/compareView";
    }

    @GetMapping("/comparison/graph")
    public String getComparisonGraph(@AuthenticationPrincipal UserDetailsImpl user,
                                @RequestParam Long eBikeId1,
                                @RequestParam Long testReportId1,
                                @RequestParam Long eBikeId2,
                                @RequestParam Long testReportId2,
                                Model model) {
        TestReport testReport1 = testReportService.getTestReport(testReportId1);
        List<BikeEvaluation> evals1 = bikeEvalService.getBikeEvalByTestReport(testReport1);
        List<ChartDataViewModel> chartData1 = bikeEvalService.generateChart(evals1);

        TestReport testReport2 = testReportService.getTestReport(testReportId2);
        List<BikeEvaluation> evals2 = bikeEvalService.getBikeEvalByTestReport(testReport2);
        List<ChartDataViewModel> chartData2 = bikeEvalService.generateChart(evals2);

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

        List<String> readableLabels = measurementTypes.stream()
                .map(bikeEvalService::camelCaseToReadable)
                .toList();

        model.addAttribute("eBikeId1", eBikeId1);
        model.addAttribute("testReportId1", testReportId1);
        model.addAttribute("bikeEval1", Map.of(
                "testResults", chartData1,
                "measurementTypes", measurementTypes,
                "readableLabels", readableLabels
        ));

        model.addAttribute("eBikeId2", eBikeId2);
        model.addAttribute("testReportId2", testReportId2);
        model.addAttribute("bikeEval2", Map.of(
                "testResults", chartData2,
                "measurementTypes", measurementTypes,
                "readableLabels", readableLabels
        ));
        model.addAttribute("role", user.getRole().toString());
        log.debug(user.getRole().toString());


        return "bikeEval/compareGraph";
    }
}
