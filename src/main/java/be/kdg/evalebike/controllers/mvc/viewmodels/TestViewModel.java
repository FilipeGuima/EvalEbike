package be.kdg.evalebike.controllers.mvc.viewmodels;

import be.kdg.evalebike.domain.TestStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TestViewModel {

    @NotNull(message = "Ebike ID is required")
    private Long ebikeId;

    private Long testReportId;

    private Boolean preTest;

    @NotNull(message = "TestBench Name is required")
    private Long testBenchName;

    private Long technicianId;

    private LocalDate date;

    private TestStatus status;

    public TestViewModel() {}


    public Long getEbikeId() {
        return ebikeId;
    }

    public void setEbikeId ( Long ebikeId) {
        this.ebikeId = ebikeId;
    }

    public Long getTestReportId() {
        return testReportId;
    }

    public void setTestReportId(Long testReportId) {
        this.testReportId = testReportId;
    }

    public Boolean getPreTest() {
        return preTest;
    }

    public void setPreTest(Boolean preTest) {
        this.preTest = preTest;
    }

    public @NotNull(message = "TestBench ID is required") Long getTestBenchId() {
        return testBenchName;
    }

    public void setTestBenchName(@NotNull(message = "TestBench ID is required") Long testBenchName) {
        this.testBenchName = testBenchName;
    }

    public @NotNull(message = "TestBench Name is required") Long getTestBenchName() {
        return testBenchName;
    }

    public Long getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(Long technicianId) {
        this.technicianId = technicianId;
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
}
