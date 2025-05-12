package be.kdg.evalebike.services;

import be.kdg.evalebike.controllers.mvc.viewmodels.ChartDataViewModel;
import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.repositories.BikeEvaluationRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class BikeEvaluationService {
    private final BikeEvaluationRepository bikeEvalRepository;

    public BikeEvaluationService(BikeEvaluationRepository bikeEvalRepository) {
        this.bikeEvalRepository = bikeEvalRepository;
    }

    public List<BikeEvaluation> getBikeEvalByTestReport(TestReport testReport) {
        return bikeEvalRepository.findAllByTestReport(testReport);
    }

    public List<ChartDataViewModel> generateChart(List<BikeEvaluation> evals) {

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

        return  evals.stream()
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
                    return new ChartDataViewModel(eval.getTimeStamp(), values, measurementTypes);
                }).toList();
    }
}
