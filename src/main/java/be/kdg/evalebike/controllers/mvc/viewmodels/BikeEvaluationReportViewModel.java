package be.kdg.evalebike.controllers.mvc.viewmodels;

import java.util.Map;

public class BikeEvaluationReportViewModel {
    private Map<String, Double> maxEnginePower;
    private Map<String, Double> maxTorque;
    private Map<String, Double> maxSupport;
    private Map<String, Double> maxWheelPower;
    private Double score;
    private Double continuousLoad;
    private Double temperatureIncrease;
    private Map<String, Double> batteryTest;
    private Map<String, String> healthBearings;

    // Getters and setters
    public Map<String, Double> getMaxEnginePower() {
        return maxEnginePower;
    }

    public void setMaxEnginePower(Map<String, Double> maxEnginePower) {
        this.maxEnginePower = maxEnginePower;
    }

    public Map<String, Double> getMaxTorque() {
        return maxTorque;
    }

    public void setMaxTorque(Map<String, Double> maxTorque) {
        this.maxTorque = maxTorque;
    }

    public Map<String, Double> getMaxSupport() {
        return maxSupport;
    }

    public void setMaxSupport(Map<String, Double> maxSupport) {
        this.maxSupport = maxSupport;
    }

    public Map<String, Double> getMaxWheelPower() {
        return maxWheelPower;
    }

    public void setMaxWheelPower(Map<String, Double> maxWheelPower) {
        this.maxWheelPower = maxWheelPower;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Double getContinuousLoad() {
        return continuousLoad;
    }

    public void setContinuousLoad(Double continuousLoad) {
        this.continuousLoad = continuousLoad;
    }

    public Double getTemperatureIncrease() {
        return temperatureIncrease;
    }

    public void setTemperatureIncrease(Double temperatureIncrease) {
        this.temperatureIncrease = temperatureIncrease;
    }

    public Map<String, Double> getBatteryTest() {
        return batteryTest;
    }

    public void setBatteryTest(Map<String, Double> batteryTest) {
        this.batteryTest = batteryTest;
    }

    public Map<String, String> getHealthBearings() {
        return healthBearings;
    }

    public void setHealthBearings(Map<String, String> healthBearings) {
        this.healthBearings = healthBearings;
    }
}
