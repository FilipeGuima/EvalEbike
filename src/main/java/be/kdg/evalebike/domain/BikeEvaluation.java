package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "BikeEvaluation")
public class BikeEvaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bikeEvaluationid;

    @ManyToOne
    @JoinColumn(name = "test_report_id", nullable = false)
    private TestReport testReport;

    private Double batteryVoltage;
    private Double batteryCurrent;
    private Double batteryCapacity;
    private Double batteryTemperatureCelsius;
    private Integer chargeStatus;
    private Integer assistanceLevel;
    private Double torqueCrankNm;
    private Double bikeWheelSpeedKmh;
    private Double cadenceRpm;
    private Double engineRpm;
    private Double enginePowerWatt;
    private Double wheelPowerWatt;
    private Double rollTorque;
    private Double loadCellN;
    private Double rolHz;
    private Double horizontalInclination;
    private Double verticalInclination;
    private Integer loadPower;
    private Boolean statusPlug;


    public BikeEvaluation(TestReport testReport, Double batteryVoltage, Double batteryCurrent, Double batteryCapacity, Double batteryTemperatureCelsius, Integer chargeStatus, Integer assistanceLevel, Double torqueCrankNm, Double bikeWheelSpeedKmh, Double cadenceRpm, Double engineRpm, Double enginePowerWatt, Double wheelPowerWatt, Double rollTorque, Double loadCellN, Double rolHz, Double horizontalInclination, Double verticalInclination, Integer loadPower, Boolean statusPlug) {
        this.testReport = testReport;
        this.batteryVoltage = batteryVoltage;
        this.batteryCurrent = batteryCurrent;
        this.batteryCapacity = batteryCapacity;
        this.batteryTemperatureCelsius = batteryTemperatureCelsius;
        this.chargeStatus = chargeStatus;
        this.assistanceLevel = assistanceLevel;
        this.torqueCrankNm = torqueCrankNm;
        this.bikeWheelSpeedKmh = bikeWheelSpeedKmh;
        this.cadenceRpm = cadenceRpm;
        this.engineRpm = engineRpm;
        this.enginePowerWatt = enginePowerWatt;
        this.wheelPowerWatt = wheelPowerWatt;
        this.rollTorque = rollTorque;
        this.loadCellN = loadCellN;
        this.rolHz = rolHz;
        this.horizontalInclination = horizontalInclination;
        this.verticalInclination = verticalInclination;
        this.loadPower = loadPower;
        this.statusPlug = statusPlug;
    }

    public BikeEvaluation() {
    }




    public TestReport getTestReport() {
        return testReport;
    }

    public void setTestReport(TestReport testReport) {
        this.testReport = testReport;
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

    public Double getBatteryTemperatureCelsius() {
        return batteryTemperatureCelsius;
    }

    public void setBatteryTemperatureCelsius(Double batteryTemperatureCelsius) {
        this.batteryTemperatureCelsius = batteryTemperatureCelsius;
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

    public Double getTorqueCrankNm() {
        return torqueCrankNm;
    }

    public void setTorqueCrankNm(Double torqueCrankNm) {
        this.torqueCrankNm = torqueCrankNm;
    }

    public Double getBikeWheelSpeedKmh() {
        return bikeWheelSpeedKmh;
    }

    public void setBikeWheelSpeedKmh(Double bikeWheelSpeedKmh) {
        this.bikeWheelSpeedKmh = bikeWheelSpeedKmh;
    }

    public Double getCadenceRpm() {
        return cadenceRpm;
    }

    public void setCadenceRpm(Double cadenceRpm) {
        this.cadenceRpm = cadenceRpm;
    }

    public Double getEngineRpm() {
        return engineRpm;
    }

    public void setEngineRpm(Double engineRpm) {
        this.engineRpm = engineRpm;
    }

    public Double getEnginePowerWatt() {
        return enginePowerWatt;
    }

    public void setEnginePowerWatt(Double enginePowerWatt) {
        this.enginePowerWatt = enginePowerWatt;
    }

    public Double getWheelPowerWatt() {
        return wheelPowerWatt;
    }

    public void setWheelPowerWatt(Double wheelPowerWatt) {
        this.wheelPowerWatt = wheelPowerWatt;
    }

    public Double getRollTorque() {
        return rollTorque;
    }

    public void setRollTorque(Double rollTorque) {
        this.rollTorque = rollTorque;
    }

    public Double getLoadCellN() {
        return loadCellN;
    }

    public void setLoadCellN(Double loadCellN) {
        this.loadCellN = loadCellN;
    }

    public Double getRolHz() {
        return rolHz;
    }

    public void setRolHz(Double rolHz) {
        this.rolHz = rolHz;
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
