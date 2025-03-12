package be.kdg.evalebike.controllers.mvc.viewmodels;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TestReportViewModel {

    @NotNull(message = "Ebike ID is required")
    private Long ebikeId;

    private Long bikeEvaluationId;

    private Boolean preTest;

    @NotNull(message = "TestBench ID is required")
    private Long testBenchId;

    private Long technicianId;

    private int totalScore;

    private String comments;

    private LocalDate date;

    private Long workShopId;

    public TestReportViewModel() {}


    public Long getEbikeId() {
        return ebikeId;
    }

    public void setEbikeId(Long ebikeId) {
        this.ebikeId = ebikeId;
    }

    public Long getBikeEvaluationId() {
        return bikeEvaluationId;
    }

    public void setBikeEvaluationId(Long bikeEvaluationId) {
        this.bikeEvaluationId = bikeEvaluationId;
    }

    public Boolean getPreTest() {
        return preTest;
    }

    public void setPreTest(Boolean preTest) {
        this.preTest = preTest;
    }

    public Long getTestBenchId() {
        return testBenchId;
    }

    public void setTestBenchId(Long testBenchId) {
        this.testBenchId = testBenchId;
    }

    public Long getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(Long technicianId) {
        this.technicianId = technicianId;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getWorkShopId() {
        return workShopId;
    }

    public void setWorkShopId(Long workShopId) {
        this.workShopId = workShopId;
    }
}
