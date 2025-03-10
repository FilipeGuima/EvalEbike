package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "TestBench")
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long serialNumber;
    @ManyToOne
    private WorkShop workShop;
    private BenchStatus benchStatus;
    @OneToMany
    private List<TestReport> testReports;

    public TestBench(long serialNumber, WorkShop workShop, BenchStatus benchStatus) {
        this.serialNumber = serialNumber;
        this.workShop = workShop;
        this.benchStatus = benchStatus;
    }

    public TestBench() {
    }

    public long getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(long serialNumber) {
        this.serialNumber = serialNumber;
    }

    public WorkShop getWorkShop() {
        return workShop;
    }

    public void setWorkShop(WorkShop workShop) {
        this.workShop = workShop;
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
}
