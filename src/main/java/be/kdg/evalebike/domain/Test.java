package be.kdg.evalebike.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "test")
public class Test {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long testId;

    @ManyToOne(fetch = FetchType.LAZY)
    private Ebike eBike;

    @Column(nullable = false)
    private boolean preTest;

    @OneToOne(fetch = FetchType.LAZY)
    private Components components;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_bench_serial_number", referencedColumnName = "serial_number", nullable = false)
    private TestBench testBench;

    @OneToOne(mappedBy = "test", fetch = FetchType.LAZY, orphanRemoval = true)
    private TestReport testReport;

    @ManyToOne(fetch = FetchType.LAZY)
    private Technician technician;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TestStatus status;

    @OneToMany(mappedBy = "test", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestError> testErrors = new ArrayList<>();

    // Constructors
    public Test() {}

    public Test(Ebike eBike, boolean preTest, TestBench testBench, LocalDate date, TestStatus status, Technician technician) {
        this.eBike = eBike;
        this.preTest = preTest;
        this.testBench = testBench;
        this.date = date;
        this.status = status;
        this.technician = technician;
    }

    public Components getComponents() {
        return components;
    }

    public void setComponents(Components components) {
        this.components = components;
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

    public long getTestBenchSerialNumber() {
        return testBench != null ? testBench.getSerialNumber() : -1;
    }


}
