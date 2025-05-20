package be.kdg.evalebike.services;

import be.kdg.evalebike.controllers.mvc.viewmodels.ChartDataViewModel;
import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.EbikeModel;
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

    public Map<String,Double> getMaxEnginePower(List<BikeEvaluation> bikeEval, double eBikeModelMaxEnginePower) {
        double maxEnginePower = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getEnginePowerWatt)
                .max()
                .orElse(0);

        Double deviationPercent = ((eBikeModelMaxEnginePower - maxEnginePower) /eBikeModelMaxEnginePower) * 100;

        return  Map.of(
                "result",maxEnginePower,
                "deviation", deviationPercent
        );
    }

    public Double getContinuousLoad(List<BikeEvaluation> bikeEval) {
        return bikeEval.stream()
                .mapToDouble(BikeEvaluation::getEnginePowerWatt)
                .average().orElse(0);
    }

    public Double getTemperatureIncrease(List<BikeEvaluation> bikeEval) {
        double maxTemp = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getBatteryTemperatureCelsius)
                .max()
                .orElse(0);

        double minTemp = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getBatteryTemperatureCelsius)
                .min()
                .orElse(0);

        return maxTemp - minTemp;
    }

    public Map<String,String> getHealthBearings(List<BikeEvaluation> bikeEval, EbikeModel eBikeModel) {
        double maxHorizontalInclination = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getHorizontalInclination)
                .max().orElse(0);
        double minHorizontalInclination = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getHorizontalInclination)
                .min().orElse(0);
        double horizontalInclination = minHorizontalInclination - maxHorizontalInclination;

        double maxVerticalInclination = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getVerticalInclination)
                .max().orElse(0);
        double minVerticalInclination = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getVerticalInclination)
                .min().orElse(0);
        double verticalInclination = minVerticalInclination - maxVerticalInclination;

        String horizontalInclinationResult = horizontalInclination < eBikeModel.getHorizontalInclinationRange() ? "Good" : "Not Good";
        String verticalInclinationResult = verticalInclination < eBikeModel.getVerticalInclinationRange() ? "Good" : "Not Good";

        return Map.of(
                "horizontal", horizontalInclinationResult,
                "vertical", verticalInclinationResult
        );
    }
}
