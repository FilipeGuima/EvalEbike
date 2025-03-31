package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "eBike")
public class Ebike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ebikeId;
    private String chassisNumber;
    private LocalDate productionDate;
    @OneToMany(mappedBy = "eBike")
    private List<Test> tests;
    @ManyToOne
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "ebike_model_id")
    private EbikeModel ebikeModel;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BikeStatus bikeStatus;

    public Ebike(Customer customer, List<Test> tests, int motorTorque, int enginePowerNominal, int enginePowerMax, int batteryMaxSupport, int batteryCapacity, String powerTrain, int mileage, String gear, String bikeSize, String motorType, LocalDate productionDate, String chassisNumber) {
        this.customer = customer;
        this.tests = tests;
        this.productionDate = productionDate;
        this.chassisNumber = chassisNumber;
    }

    public Ebike() {
    }

    public long getEbikeId() {
        return ebikeId;
    }

    public void setEbikeId(long ebikeId) {
        this.ebikeId = ebikeId;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    public LocalDate getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(LocalDate productionDate) {
        this.productionDate = productionDate;
    }

    public List<Test> getTests() {
        return tests;
    }

    public void setTests(List<Test> tests) {
        this.tests = tests;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public EbikeModel getEbikeModel() {
        return ebikeModel;
    }

    public void setEbikeModel(EbikeModel ebikeModel) {
        this.ebikeModel = ebikeModel;
    }

    public BikeStatus getBikeStatus() {
        return bikeStatus;
    }

    public void setBikeStatus(BikeStatus bikeStatus) {
        this.bikeStatus = bikeStatus;
    }
}
