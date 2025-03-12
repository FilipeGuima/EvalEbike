package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Test_Bench")
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long serialNumber;
    
    @ManyToOne
    @JoinColumn(name = "workshop_id")
    private WorkShop workshop;
    
    private BenchStatus benchStatus;
    
    @OneToMany(mappedBy = "testBench")
    private List<TestReport> testReports;

    public TestBench(long serialNumber, WorkShop workshop, BenchStatus benchStatus) {
        this.serialNumber = serialNumber;
        this.workshop = workshop;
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

    public WorkShop getWorkshop() {
        return workshop;
    }

    public void setWorkshop(WorkShop workShop) {
        this.workshop = workShop;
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
