package be.kdg.evalebike.domain;

import java.util.List;

public class TestBench {
    private long serialNumber;
    private WorkShop workShop;
    private BenchStatus benchStatus;
    private List<TestReport> testReports;

    public TestBench(long serialNumber, WorkShop workShop, BenchStatus benchStatus) {
        this.serialNumber = serialNumber;
        this.workShop = workShop;
        this.benchStatus = benchStatus;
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
