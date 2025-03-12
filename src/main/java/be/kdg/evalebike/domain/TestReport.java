package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "TestReport")
public class TestReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;
    
    @ManyToOne
    private Ebike ebike;
    
    @OneToOne
    private BikeEvaluation bikeEvaluation;
    
    private Boolean preTest;
    
    @ManyToOne
    private TestBench testBench;
    
    @ManyToOne
    private Technician technician;
    
    private int totalScore;
    
    private String comments;
    
    private LocalDate date;
    
    @ManyToOne
    private WorkShop workShop;

    public TestReport(Ebike ebike, Boolean preTest, TestBench testBench, Technician technician, LocalDate date, WorkShop workShop) {
        this.ebike = ebike;
        this.preTest = preTest;
        this.testBench = testBench;
        this.technician = technician;
        this.date = date;
        this.workShop = workShop;
    }

    public TestReport(Ebike ebike, Boolean preTest, TestBench testBench, Technician technician, LocalDate date, WorkShop workShop) {
        this.ebike = ebike;
        this.preTest = preTest;
        this.testBench = testBench;
        this.technician = technician;
        this.date = date;
        this.workShop = workShop;
    }



    public TestReport() {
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

    public BikeEvaluation getBikeEvaluationCSV() {
        return bikeEvaluation;
    }

    public void setBikeEvaluationCSV(BikeEvaluation bikeEvaluation) {
        this.bikeEvaluation = bikeEvaluation;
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
