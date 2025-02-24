package be.kdg.evalebike.domain;

import java.time.LocalDateTime;
import java.util.List;

public class BikeEvaluationCSV {
    private Long bikeEvaluationID;
    private List<LocalDateTime> dateTime;
    private List<Float> batteryVoltage;
    private List<Float> batteryCurrent;
    private List<Float> batteryCapacity;
    private List<Float> batteryTemp;
    private List<Integer> chargeStatus;
    private List<Integer> assistanceLevel;
    private List<Integer> torqueCrank;
    private List<Float> wheelSpeed;
    private List<Float> cadence;
    private List<Integer> engine;
    private List<Float> enginePower;
    private List<Float> wheelPower;
    private List<Float> rollTorque;
    private List<Float> loadCell;
    private List<Float> roll;
    private List<Float> horizontalInclination;
    private List<Float> verticalInclination;
    private List<Integer> loadPower;
    private List<Boolean> statusPlug;

    // Constructor
    public BikeEvaluationCSV(Long bikeEvaluationID, List<LocalDateTime> dateTime, List<Float> batteryVoltage,
                          List<Float> batteryCurrent, List<Float> batteryCapacity, List<Float> batteryTemp,
                          List<Integer> chargeStatus, List<Integer> assistanceLevel, List<Integer> torqueCrank,
                          List<Float> wheelSpeed, List<Float> cadence, List<Integer> engine,
                          List<Float> enginePower, List<Float> wheelPower, List<Float> rollTorque,
                          List<Float> loadCell, List<Float> roll, List<Float> horizontalInclination,
                          List<Float> verticalInclination, List<Integer> loadPower, List<Boolean> statusPlug) {
        this.bikeEvaluationID = bikeEvaluationID;
        this.dateTime = dateTime;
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

    // Getters and Setters
    public Long getBikeEvaluationID() {
        return bikeEvaluationID;
    }

    public void setBikeEvaluationID(Long bikeEvaluationID) {
        this.bikeEvaluationID = bikeEvaluationID;
    }

    public List<LocalDateTime> getDateTime() {
        return dateTime;
    }

    public void setDateTime(List<LocalDateTime> dateTime) {
        this.dateTime = dateTime;
    }

    public List<Float> getBatteryVoltage() {
        return batteryVoltage;
    }

    public void setBatteryVoltage(List<Float> batteryVoltage) {
        this.batteryVoltage = batteryVoltage;
    }

    public List<Float> getBatteryCurrent() {
        return batteryCurrent;
    }

    public void setBatteryCurrent(List<Float> batteryCurrent) {
        this.batteryCurrent = batteryCurrent;
    }

    public List<Float> getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(List<Float> batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public List<Float> getBatteryTemp() {
        return batteryTemp;
    }

    public void setBatteryTemp(List<Float> batteryTemp) {
        this.batteryTemp = batteryTemp;
    }

    public List<Integer> getChargeStatus() {
        return chargeStatus;
    }

    public void setChargeStatus(List<Integer> chargeStatus) {
        this.chargeStatus = chargeStatus;
    }

    public List<Integer> getAssistanceLevel() {
        return assistanceLevel;
    }

    public void setAssistanceLevel(List<Integer> assistanceLevel) {
        this.assistanceLevel = assistanceLevel;
    }

    public List<Integer> getTorqueCrank() {
        return torqueCrank;
    }

    public void setTorqueCrank(List<Integer> torqueCrank) {
        this.torqueCrank = torqueCrank;
    }

    public List<Float> getWheelSpeed() {
        return wheelSpeed;
    }

    public void setWheelSpeed(List<Float> wheelSpeed) {
        this.wheelSpeed = wheelSpeed;
    }

    public List<Float> getCadence() {
        return cadence;
    }

    public void setCadence(List<Float> cadence) {
        this.cadence = cadence;
    }

    public List<Integer> getEngine() {
        return engine;
    }

    public void setEngine(List<Integer> engine) {
        this.engine = engine;
    }

    public List<Float> getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(List<Float> enginePower) {
        this.enginePower = enginePower;
    }

    public List<Float> getWheelPower() {
        return wheelPower;
    }

    public void setWheelPower(List<Float> wheelPower) {
        this.wheelPower = wheelPower;
    }

    public List<Float> getRollTorque() {
        return rollTorque;
    }

    public void setRollTorque(List<Float> rollTorque) {
        this.rollTorque = rollTorque;
    }

    public List<Float> getLoadCell() {
        return loadCell;
    }

    public void setLoadCell(List<Float> loadCell) {
        this.loadCell = loadCell;
    }

    public List<Float> getRoll() {
        return roll;
    }

    public void setRoll(List<Float> roll) {
        this.roll = roll;
    }

    public List<Float> getHorizontalInclination() {
        return horizontalInclination;
    }

    public void setHorizontalInclination(List<Float> horizontalInclination) {
        this.horizontalInclination = horizontalInclination;
    }

    public List<Float> getVerticalInclination() {
        return verticalInclination;
    }

    public void setVerticalInclination(List<Float> verticalInclination) {
        this.verticalInclination = verticalInclination;
    }

    public List<Integer> getLoadPower() {
        return loadPower;
    }

    public void setLoadPower(List<Integer> loadPower) {
        this.loadPower = loadPower;
    }

    public List<Boolean> getStatusPlug() {
        return statusPlug;
    }

    public void setStatusPlug(List<Boolean> statusPlug) {
        this.statusPlug = statusPlug;
    }

    public void dataDecoded() {
        System.out.println("Decoding data...");
    }
}
