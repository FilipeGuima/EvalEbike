package be.kdg.evalebike.services;

import be.kdg.evalebike.controllers.mvc.viewmodels.BikeEvaluationReportViewModel;
import be.kdg.evalebike.controllers.mvc.viewmodels.ChartDataViewModel;
import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.EbikeModel;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.repositories.BikeEvaluationRepository;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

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

    public BikeEvaluationReportViewModel getEvaluationReport(List<BikeEvaluation> bikeEval, EbikeModel model) {
        var report = new BikeEvaluationReportViewModel();

        var maxEnginePower = getMaxEnginePower(bikeEval, model.getEnginePowerMax());
        var maxTorque = getMotorTorque(bikeEval, model.getMotorTorque());
        var maxSupport = getMaxSupport(maxEnginePower.get("deviation"), model.getBatteryMaxSupport());
        var maxWheelPower = getWheelPower(bikeEval, model.getEnginePowerMax());

        List<Double> deviations = List.of(
                maxEnginePower.get("deviation"),
                maxTorque.get("deviation"),
                maxSupport.get("deviation"),
                maxWheelPower.get("deviation")
        );

        report.setMaxEnginePower(maxEnginePower);
        report.setMaxTorque(maxTorque);
        report.setMaxSupport(maxSupport);
        report.setMaxWheelPower(maxWheelPower);
        report.setScore(calculateScore(deviations));
        report.setContinuousLoad(getContinuousLoad(bikeEval));
        report.setTemperatureIncrease(getTemperatureIncrease(bikeEval));
        report.setBatteryTest(getAvailableCapacity(bikeEval, model.getBatteryCapacity()));
        report.setHealthBearings(getHealthBearings(bikeEval, model));

        return report;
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
    public Map<String,Double> getMotorTorque(List<BikeEvaluation> bikeEval, double eBikeMotorTorque) {
        double maxTorque = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getRollTorque)
                .max()
                .orElse(0);

        Double deviationPercent = ((eBikeMotorTorque - maxTorque) /eBikeMotorTorque) * 100;

        return  Map.of(
                "result",maxTorque,
                "deviation", deviationPercent
        );
    }

    public Map<String,Double> getWheelPower(List<BikeEvaluation> bikeEval, double eBikeModelMaxEnginePower) {
        double maxWheelPower = bikeEval.stream()
                .mapToDouble(BikeEvaluation::getWheelPowerWatt)
                .max()
                .orElse(0);

        Double deviationPercent = ((eBikeModelMaxEnginePower - maxWheelPower) /eBikeModelMaxEnginePower) * 100;

        return  Map.of(
                "result",maxWheelPower,
                "deviation", deviationPercent
        );
    }

    public Map<String,Double> getMaxSupport(double maxEngineDeviation, double eBikeMaxSupport) {
        Double maxSupport = (eBikeMaxSupport / (100 + maxEngineDeviation)) * 100;
        Double deviation = (eBikeMaxSupport - maxSupport) / eBikeMaxSupport * 100;
        return  Map.of(
                "result",maxSupport,
                "deviation", deviation
        );
    }

    public Map<String,Double> getAvailableCapacity(List<BikeEvaluation> bikeEval, double eBikeCapacity) {
        List<Instant> timestamps = bikeEval.stream()
                .map(be -> LocalDateTime.parse(be.getTimeStamp()).atZone(ZoneId.of("Europe/Brussels")).toInstant())
                .toList();

        List<Double> voltages = bikeEval.stream()
                .map(BikeEvaluation::getBatteryVoltage)
                .toList();

        List<Double> currents = bikeEval.stream()
                .map(BikeEvaluation::getBatteryCurrent)
                .toList();

        double totalEnergyWattSeconds = 0.0;
        for (int i = 1; i < bikeEval.size(); i++) {
            double deltaSeconds = Duration.between(timestamps.get(i - 1), timestamps.get(i)).toNanos() / 1_000_000_000.0;
            double power = voltages.get(i - 1) * currents.get(i - 1);
            totalEnergyWattSeconds += power * deltaSeconds;
        }

        double availableCapacity = totalEnergyWattSeconds / 3600.0;
        double deviation = (availableCapacity/eBikeCapacity) * 100;

        return Map.of(
                "result",availableCapacity,
                "deviation", deviation
        );
    }

    public double calculateScore(List<Double> deviationPercentages) {
        double avgDeviation = deviationPercentages.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        double score = 100.0 - avgDeviation;
        return Math.max(0.0, score); // never below 0
    }

    public String camelCaseToReadable(String camelCase) {
        StringBuilder result = new StringBuilder();
        for (char c : camelCase.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append(" ").append(c);
            } else {
                result.append(c);
            }
        }
        return result.toString().trim().replaceAll("^[a-z]", String.valueOf(result.charAt(0)).toUpperCase());
    }

}
