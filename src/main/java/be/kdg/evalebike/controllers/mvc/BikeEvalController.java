package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.controllers.mvc.viewmodels.ChartDataViewModel;
import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.services.BikeEvaluationService;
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

    public BikeEvalController(BikeEvaluationService bikeEvalService) {
        this.bikeEvalService = bikeEvalService;
    }

    @GetMapping("/{eBikeId}/2")
    private String getGraphs(@PathVariable Long eBikeId, Model model) {
        List<BikeEvaluation> evals = bikeEvalService.getLastBikeEvaluation(eBikeId);

        List<String> measurementTypes = List.of(
                "batteryVoltage",
                "batteryCurrent",
                "batteryCapacity",
                "batteryTemperatureCelsius",
                "enginePowerWatt",
                "wheelPowerWatt",
                "bikeWheelSpeedKmh",
                "torqueCrankNm"
                // add more as needed
        );

        List<ChartDataViewModel> chartData = evals.stream()
                .map(eval -> {
                    Map<String, Double> values = new HashMap<>();
                    measurementTypes.forEach(type -> {
                        try {
                            var field = BikeEvaluation.class.getDeclaredField(type);
                            field.setAccessible(true);
                            Object value = field.get(eval);
                            if (value instanceof Number) {
                                values.put(type, ((Number) value).doubleValue());
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                    return new ChartDataViewModel(eval.getTimeStamp(), values);
                }).toList();

        model.addAttribute("bikeEval", Map.of(
                "testResults", chartData,
                "measurementTypes", measurementTypes
        ));

        return "bikeEval/graphs";
    }
}
