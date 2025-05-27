package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "test_bench")
public class TestBench {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "serial_number")
    private long serialNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    private WorkShop workshop;

    private BenchStatus benchStatus;

    private LocalDate creationDate;

    @OneToMany(mappedBy = "testBench", orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Test> testReports;

    public TestBench(WorkShop workShop, BenchStatus benchStatus, LocalDate creationDate) {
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

    public List<Test> getTests() {
        return testReports;
    }

    public void setTests(List<Test> testReports) {
        this.testReports = testReports;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public List<Test> getTestReports() {
        return testReports;
    }

    public void setTestReports(List<Test> testReports) {
        this.testReports = testReports;
    }

    public void setTechnician(Object o) {
    }
}
