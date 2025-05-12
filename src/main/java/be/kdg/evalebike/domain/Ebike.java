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
    private LocalDate registrationDate;
    @OneToMany(mappedBy = "eBike", orphanRemoval = true)
    private List<Test> tests;
    @ManyToOne(fetch = FetchType.LAZY)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private EbikeModel ebikeModel;

    public Ebike(Customer customer, List<Test> tests, int motorTorque, int enginePowerNominal, int enginePowerMax, int batteryMaxSupport, int batteryCapacity, String powerTrain, int mileage, String gear, String bikeSize, String motorType, LocalDate registrationDate, String chassisNumber) {
        this.customer = customer;
        this.tests = tests;
        this.registrationDate = registrationDate;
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

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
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
}
