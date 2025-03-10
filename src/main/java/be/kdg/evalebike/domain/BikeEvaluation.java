package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "BikeEvaluation")
public class BikeEvaluation {
    @EmbeddedId
    private BikeEvaluationId id;

    @OneToOne
    private TestReport testReport;

    private Double batteryVoltage;
    private Double batteryCurrent;
    private Double batteryCapacity;
    private Double batteryTemp;
    private Integer chargeStatus;
    private Integer assistanceLevel;
    private Integer torqueCrank;
    private Double wheelSpeed;
    private Double cadence;
    private Integer engine;
    private Double enginePower;
    private Double wheelPower;
    private Double rollTorque;
    private Double loadCell;
    private Double roll;
    private Double horizontalInclination;
    private Double verticalInclination;
    private Integer loadPower;
    private Boolean statusPlug;

    public BikeEvaluation(BikeEvaluationId id, TestReport testReport, Double batteryVoltage,
                          Double batteryCurrent, Double batteryCapacity, Double batteryTemp,
                          Integer chargeStatus, Integer assistanceLevel, Integer torqueCrank,
                          Double wheelSpeed, Double cadence, Integer engine,
                          Double enginePower, Double wheelPower, Double rollTorque,
                          Double loadCell, Double roll, Double horizontalInclination,
                          Double verticalInclination, Integer loadPower, Boolean statusPlug) {
        this.id = id;
        this.testReport = testReport;
        this.batteryVoltage = batteryVoltage;
        this.batteryCurrent = batteryCurrent;
        this.batteryCapacity = batteryCapacity;
        this.batteryTemp = batteryTemp;
        this.chargeStatus = chargeStatus;
        this.assistanceLevel = assistanceLevel;
        this.torqueCrank = torqueCrank;
        this.wheelSpeed = wheelSpeed;
        this.cadence = cadence;
        this.engine = engine;
        this.enginePower = enginePower;
        this.wheelPower = wheelPower;
        this.rollTorque = rollTorque;
        this.loadCell = loadCell;
        this.roll = roll;
        this.horizontalInclination = horizontalInclination;
        this.verticalInclination = verticalInclination;
        this.loadPower = loadPower;
        this.statusPlug = statusPlug;
    }

    public BikeEvaluation() {
    }

    public BikeEvaluationId getId() {
        return id;
    }

    public void setId(BikeEvaluationId id) {
        this.id = id;
    }

    public Double getBatteryVoltage() {
        return batteryVoltage;
    }

    public void setBatteryVoltage(Double batteryVoltage) {
        this.batteryVoltage = batteryVoltage;
    }

    public Double getBatteryCurrent() {
        return batteryCurrent;
    }

    public void setBatteryCurrent(Double batteryCurrent) {
        this.batteryCurrent = batteryCurrent;
    }

    public Double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(Double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public Double getBatteryTemp() {
        return batteryTemp;
    }

    public void setBatteryTemp(Double batteryTemp) {
        this.batteryTemp = batteryTemp;
    }

    public Integer getChargeStatus() {
        return chargeStatus;
    }

    public void setChargeStatus(Integer chargeStatus) {
        this.chargeStatus = chargeStatus;
    }

    public Integer getAssistanceLevel() {
        return assistanceLevel;
    }

    public void setAssistanceLevel(Integer assistanceLevel) {
        this.assistanceLevel = assistanceLevel;
    }

    public Integer getTorqueCrank() {
        return torqueCrank;
    }

    public void setTorqueCrank(Integer torqueCrank) {
        this.torqueCrank = torqueCrank;
    }

    public Double getWheelSpeed() {
        return wheelSpeed;
    }

    public void setWheelSpeed(Double wheelSpeed) {
        this.wheelSpeed = wheelSpeed;
    }

    public Double getCadence() {
        return cadence;
    }

    public void setCadence(Double cadence) {
        this.cadence = cadence;
    }

    public Integer getEngine() {
        return engine;
    }

    public void setEngine(Integer engine) {
        this.engine = engine;
    }

    public Double getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(Double enginePower) {
        this.enginePower = enginePower;
    }

    public Double getWheelPower() {
        return wheelPower;
    }

    public void setWheelPower(Double wheelPower) {
        this.wheelPower = wheelPower;
    }

    public Double getRollTorque() {
        return rollTorque;
    }

    public void setRollTorque(Double rollTorque) {
        this.rollTorque = rollTorque;
    }

    public Double getLoadCell() {
        return loadCell;
    }

    public void setLoadCell(Double loadCell) {
        this.loadCell = loadCell;
    }

    public Double getRoll() {
        return roll;
    }

    public void setRoll(Double roll) {
        this.roll = roll;
    }

    public Double getHorizontalInclination() {
        return horizontalInclination;
    }

    public void setHorizontalInclination(Double horizontalInclination) {
        this.horizontalInclination = horizontalInclination;
    }

    public Double getVerticalInclination() {
        return verticalInclination;
    }

    public void setVerticalInclination(Double verticalInclination) {
        this.verticalInclination = verticalInclination;
    }

    public Integer getLoadPower() {
        return loadPower;
    }

    public void setLoadPower(Integer loadPower) {
        this.loadPower = loadPower;
    }

    public Boolean getStatusPlug() {
        return statusPlug;
    }

    public void setStatusPlug(Boolean statusPlug) {
        this.statusPlug = statusPlug;
    }

    public void dataDecoded() {
        System.out.println("Decoding data...");
    }
}
