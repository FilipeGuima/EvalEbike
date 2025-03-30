package be.kdg.evalebike.domain;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "test")
public class Test {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long testId;

    @ManyToOne
    @JoinColumn(name = "ebike_id", nullable = false)
    private Ebike eBike;

    @Column(nullable = false)
    private boolean preTest;

    @ManyToOne
    @JoinColumn(name = "test_bench_id", nullable = false)
    private TestBench testBench;

    @OneToOne
    @JoinColumn(name = "test_report_id")
    private TestReport testReport;

    @ManyToOne
    @JoinColumn(name = "technician_id")
    private Technician technician;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TestStatus status;


    // Constructors
    public Test() {}

    public Test(Ebike eBike, boolean preTest, TestBench testBench, LocalDate date, TestStatus status) {
        this.eBike = eBike;
        this.preTest = preTest;
        this.testBench = testBench;
        this.date = date;
        this.status = status;
    }

    // Getters and Setters
    public Long getTestID() {
        return testId;
    }

    public void setTestID(Long testID) {
        this.testId = testID;
    }

    public Ebike geteBike() {
        return eBike;
    }

    public void seteBike(Ebike eBike) {
        this.eBike = eBike;
    }

    public boolean isPreTest() {
        return preTest;
    }

    public void setPreTest(boolean preTest) {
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public TestStatus getStatus() {
        return status;
    }

    public void setStatus(TestStatus status) {
        this.status = status;
    }

    public TestReport getTestReport() {
        return testReport;
    }

    public void setTestReport(TestReport testReport) {
        this.testReport = testReport;
    }
}
