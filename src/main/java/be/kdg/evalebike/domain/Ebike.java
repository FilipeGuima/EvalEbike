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
    private String motorType;
    private String bikeSize;
    private String gear;
    private int mileage;
    private String powerTrain;
    private int batteryCapacity;
    private int batteryMaxSupport;
    private int enginePowerMax;
    private int enginePowerNominal;
    private int motorTorque;
    @OneToMany(mappedBy = "ebike")
    private List<TestReport> testReports;
    @ManyToOne
    private Customer customer;

    public Ebike(Customer customer, List<TestReport> testReports, int motorTorque, int enginePowerNominal, int enginePowerMax, int batteryMaxSupport, int batteryCapacity, String powerTrain, int mileage, String gear, String bikeSize, String motorType, LocalDate productionDate, String chassisNumber) {
        this.customer = customer;
        this.testReports = testReports;
        this.motorTorque = motorTorque;
        this.enginePowerNominal = enginePowerNominal;
        this.enginePowerMax = enginePowerMax;
        this.batteryMaxSupport = batteryMaxSupport;
        this.batteryCapacity = batteryCapacity;
        this.powerTrain = powerTrain;
        this.mileage = mileage;
        this.gear = gear;
        this.bikeSize = bikeSize;
        this.motorType = motorType;
        this.productionDate = productionDate;
        this.chassisNumber = chassisNumber;
    }

    @ManyToOne
    @JoinColumn(name = "ebike_model_id")
    private EbikeModel ebikeModel;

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

    public String getMotorType() {
        return motorType;
    }

    public void setMotorType(String motorType) {
        this.motorType = motorType;
    }

    public String getBikeSize() {
        return bikeSize;
    }

    public void setBikeSize(String bikeSize) {
        this.bikeSize = bikeSize;
    }

    public String getGear() {
        return gear;
    }

    public void setGear(String gear) {
        this.gear = gear;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public String getPowerTrain() {
        return powerTrain;
    }

    public void setPowerTrain(String powerTrain) {
        this.powerTrain = powerTrain;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryMaxSupport() {
        return batteryMaxSupport;
    }

    public void setBatteryMaxSupport(int batteryMaxSupport) {
        this.batteryMaxSupport = batteryMaxSupport;
    }

    public int getEnginePowerMax() {
        return enginePowerMax;
    }

    public void setEnginePowerMax(int enginePowerMax) {
        this.enginePowerMax = enginePowerMax;
    }

    public int getEnginePowerNominal() {
        return enginePowerNominal;
    }

    public void setEnginePowerNominal(int enginePowerNominal) {
        this.enginePowerNominal = enginePowerNominal;
    }

    public int getMotorTorque() {
        return motorTorque;
    }

    public void setMotorTorque(int motorTorque) {
        this.motorTorque = motorTorque;
    }

    public List<TestReport> getTestReports() {
        return testReports;
    }

    public void setTestReports(List<TestReport> testReports) {
        this.testReports = testReports;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
