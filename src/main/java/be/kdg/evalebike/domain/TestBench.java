package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "TestBench")
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long serialNumber;

    @ManyToOne
    @JoinColumn(name = "workshop_id")
    private WorkShop workshop;

    private BenchStatus benchStatus;

    private LocalDate creationDate;

    @OneToMany(mappedBy = "testBench")
    private List<TestReport> testReports;

    public TestBench(long serialNumber, WorkShop workShop, BenchStatus benchStatus, LocalDate creationDate) {
        this.serialNumber = serialNumber;
        this.workshop = workShop;
        this.benchStatus = benchStatus;
        this.creationDate = creationDate;
    }

    public TestBench() {
    }

    public long getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(long serialNumber) {
        this.serialNumber = serialNumber;
    }

    public WorkShop getWorkshop() {
        return workshop;
    }

    public void setWorkshop(WorkShop workshop) {
        this.workshop = workshop;
    }

    public BenchStatus getBenchStatus() {
        return benchStatus;
    }

    public void setBenchStatus(BenchStatus benchStatus) {
        this.benchStatus = benchStatus;
    }

    public List<TestReport> getTestReports() {
        return testReports;
    }

    public void setTestReports(List<TestReport> testReports) {
        this.testReports = testReports;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }
}
