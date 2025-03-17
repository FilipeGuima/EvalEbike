package be.kdg.evalebike.controllers.mvc.viewmodels;

import be.kdg.evalebike.domain.TestStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TestViewModel {

    @NotNull(message = "Ebike ID is required")
    private Long ebikeId;

    private Long testReportId;

    private Boolean preTest;

    @NotNull(message = "TestBench ID is required")
    private Long testBenchId;

    private Long technicianId;

    private LocalDate date;

    private TestStatus status;

    public TestViewModel() {}


    public @NotNull(message = "Ebike ID is required") Long getEbikeId() {
        return ebikeId;
    }

    public void setEbikeId(@NotNull(message = "Ebike ID is required") Long ebikeId) {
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
        return testBenchId;
    }

    public void setTestBenchId(@NotNull(message = "TestBench ID is required") Long testBenchId) {
        this.testBenchId = testBenchId;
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
