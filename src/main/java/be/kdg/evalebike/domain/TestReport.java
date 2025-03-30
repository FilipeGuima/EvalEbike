package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TestReport")
public class TestReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    @OneToOne
    @JoinColumn(name = "test_id")
    private Test test;

    @Column(nullable = false)
    private String generatedId;

    @OneToMany(mappedBy = "testReport", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<BikeEvaluation> evaluations = new ArrayList<>();

    @Column(nullable = false)
    private Boolean preTest;
//
//    @ManyToOne
//    @JoinColumn(name = "test_bench_id", nullable = false)
//    private TestBench testBench;
    
//    @ManyToOne
//    @JoinColumn(name = "technician_id")
//    private Technician technician;

    @Column
    private int totalScore;

    @Column
    private String comments;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String type;


    public TestReport() {
    }

    public String getGeneratedId() {
        return generatedId;
    }

    public void setGeneratedId(String generatedId) {
        this.generatedId = generatedId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public List<BikeEvaluation> getEvaluations() {
        return evaluations;
    }

    public void setEvaluations(List<BikeEvaluation> evaluations) {
        this.evaluations = evaluations;
    }

    public Boolean getPreTest() {
        return preTest;
    }

    public void setPreTest(Boolean preTest) {
        this.preTest = preTest;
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


    public Test getTest() {
        return test;
    }

    public void setTest(Test test) {
        this.test = test;
    }
}
