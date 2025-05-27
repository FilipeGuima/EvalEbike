package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "workshop")
public class WorkShop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workshopId;
    private String name;

    @ManyToOne
    private WorkShopOwner owner;

    @OneToMany(mappedBy = "workshop", orphanRemoval = true)
    private List<TestBench> testBenches;

    @OneToMany(mappedBy = "workshop", orphanRemoval = true)
    private List<Technician> Technicians;

    private String location;

    public WorkShop(String location, List<Technician> technicians, List<TestBench> testBenches, WorkShopOwner owner, String name) {
        this.location = location;
        Technicians = technicians;
        this.testBenches = testBenches;
        this.owner = owner;
        this.name = name;
    }

    public WorkShop() {
    }
    public WorkShop(String name, String location, WorkShopOwner owner) {
        this.name = name;
        this.location = location;
        this.owner = owner;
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

    public WorkShopOwner getOwner() {
        return owner;
    }

    public void setOwner(WorkShopOwner owner) {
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
