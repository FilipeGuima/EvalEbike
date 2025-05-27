package be.kdg.evalebike.controllers.mvc.viewmodels;

import be.kdg.evalebike.domain.TestStatus;

import java.time.LocalDate;

public class TestViewModel {

    private Long ebikeId;

    private Boolean preTest;

    private Long testBenchId;

    private Long technicianId;

    private LocalDate date;

    private TestStatus status;

    private Long serialId;

    private Long workshopId;

    public TestViewModel() {}


    public Long getEbikeId() {
        return ebikeId;
    }

    public void setEbikeId ( Long ebikeId) {
        this.ebikeId = ebikeId;
    }

    public Boolean getPreTest() {
        return preTest;
    }

    public void setPreTest(Boolean preTest) {
        this.preTest = preTest;
    }

    public Long getTestBenchId() {
        return testBenchId;
    }

    public void setTestBenchId( Long testBenchId) {
        this.testBenchId = testBenchId;
    }

    public Long  getSerialId() {
        return serialId;
    }

    public void setSerialId(Long serialId) {
        this.serialId = serialId;
    }


    public Long getWorkshopId() {
        return workshopId;
    }

    public void setWorkshopId(Long workshopId) {
        this.workshopId = workshopId;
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
