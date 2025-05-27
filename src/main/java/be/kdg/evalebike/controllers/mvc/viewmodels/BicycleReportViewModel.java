package be.kdg.evalebike.controllers.mvc.viewmodels;

import java.time.LocalDateTime;

public class BicycleReportViewModel {
    private Long testId;
    private Long bicycleId;
    private LocalDateTime testDate;
    private String testStatus;
    private String batteryHealth;
    private String motorPerformance;

    public BicycleReportViewModel(Long testId, Long bicycleId, LocalDateTime testDate,
                                  String testStatus, String batteryHealth, String motorPerformance) {
        this.testId = testId;
        this.bicycleId = bicycleId;
        this.testDate = testDate;
        this.testStatus = testStatus;
        this.batteryHealth = batteryHealth;
        this.motorPerformance = motorPerformance;
    }

    public Long getTestId() { return testId; }
    public Long getBicycleId() { return bicycleId; }
    public LocalDateTime getTestDate() { return testDate; }
    public String getTestStatus() { return testStatus; }
    public String getBatteryHealth() { return batteryHealth; }
    public String getMotorPerformance() { return motorPerformance; }
}