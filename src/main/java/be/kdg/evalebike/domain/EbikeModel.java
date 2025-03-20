package be.kdg.evalebike.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "eBikeModel")
public class EbikeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long ebikeModelId;
    private String model;
    private String type;
    private String brand;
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

    @OneToMany(mappedBy = "ebikeModel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ebike> ebikes;


    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    public EbikeModel(Customer customer, int motorTorque, int enginePowerNominal,
                      int enginePowerMax, int batteryMaxSupport, int batteryCapacity, String powerTrain, int mileage,
                      String gear, String bikeSize, String motorType,String model, String brand, String type ) {
        this.customer = customer;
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
        this.model = model;
        this.brand = brand;
        this.type = type;
    }

    public EbikeModel() {

    }

    public long getEbikeModelId() { return ebikeModelId; }
    public void setEbikeModelId(long ebikeModelId) { this.ebikeModelId = ebikeModelId; }

    public List<Ebike> getEbikes() { return ebikes; }
    public void setEbikes(List<Ebike> ebikes) { this.ebikes = ebikes; }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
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

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
