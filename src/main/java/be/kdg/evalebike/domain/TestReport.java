package be.kdg.evalebike.domain;

import java.time.LocalDate;

public class TestReport {
    private Long reportId;
    private Ebike ebike;
    private BikeEvaluationCSV bikeEvaluationCSV;
    private Boolean preTest;
    private TestBench testBench;
    private Technician technician;
    private int totalScore;
    private String comments;
    private LocalDate date;
    private WorkShop workShop;

    public TestReport(Ebike ebike, BikeEvaluationCSV bikeEvaluationCSV, Boolean preTest, TestBench testBench, Technician technician, int totalScore, String comments, LocalDate date, WorkShop workShop) {
        this.ebike = ebike;
        this.bikeEvaluationCSV = bikeEvaluationCSV;
        this.preTest = preTest;
        this.testBench = testBench;
        this.technician = technician;
        this.totalScore = totalScore;
        this.comments = comments;
        this.date = date;
        this.workShop = workShop;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public Ebike getEbike() {
        return ebike;
    }

    public void setEbike(Ebike ebike) {
        this.ebike = ebike;
    }

    public BikeEvaluationCSV getBikeEvaluationCSV() {
        return bikeEvaluationCSV;
    }

    public void setBikeEvaluationCSV(BikeEvaluationCSV bikeEvaluationCSV) {
        this.bikeEvaluationCSV = bikeEvaluationCSV;
    }

    public Boolean getPreTest() {
        return preTest;
    }

    public void setPreTest(Boolean preTest) {
        this.preTest = preTest;
    }

    public TestBench getTestBench() {
        return testBench;
    }

    public void setTestBench(TestBench testBench) {
        this.testBench = testBench;
    }

    public Technician getTechnician() {
        return technician;
    }

    public void setTechnician(Technician technician) {
        this.technician = technician;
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

    public WorkShop getWorkShop() {
        return workShop;
    }

    public void setWorkShop(WorkShop workShop) {
        this.workShop = workShop;
    }
}
