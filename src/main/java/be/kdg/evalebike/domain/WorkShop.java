package be.kdg.evalebike.domain;

import java.util.List;

public class WorkShop {
    private Long workshopId;
    private String name;
    private User owner;
    private List<TestBench> testBenches;
    private List<Technician> Technicians;
    private String location;

    public WorkShop(String location, List<Technician> technicians, List<TestBench> testBenches, User owner, String name) {
        this.location = location;
        Technicians = technicians;
        this.testBenches = testBenches;
        this.owner = owner;
        this.name = name;
    }

    public Long getWorkshopId() {
        return workshopId;
    }

    public void setWorkshopId(Long workshopId) {
        this.workshopId = workshopId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public List<TestBench> getTestBenches() {
        return testBenches;
    }

    public void setTestBenches(List<TestBench> testBenches) {
        this.testBenches = testBenches;
    }

    public List<Technician> getTechnicians() {
        return Technicians;
    }

    public void setTechnicians(List<Technician> technicians) {
        Technicians = technicians;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
