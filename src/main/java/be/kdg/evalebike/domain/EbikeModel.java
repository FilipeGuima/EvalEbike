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
    private String brand;
    private String motorType;
    private String bikeSize;
    private String gearType;
    private int mileage;
    private String powerTrain;
    private int batteryCapacity;
    private int batteryMaxSupport;
    private int enginePowerMax;
    private int enginePowerNominal;
    private int motorTorque;
    private double horizontalInclinationRange;
    private double verticalInclinationRange;

    @OneToMany(mappedBy = "ebikeModel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ebike> ebikes;

    public EbikeModel( int motorTorque, int enginePowerNominal,
                      int enginePowerMax, int batteryMaxSupport, int batteryCapacity, String powerTrain, int mileage,
                      String gearType, String bikeSize, String motorType,String model, String brand ) {
        this.motorTorque = motorTorque;
        this.enginePowerNominal = enginePowerNominal;
        this.enginePowerMax = enginePowerMax;
        this.batteryMaxSupport = batteryMaxSupport;
        this.batteryCapacity = batteryCapacity;
        this.powerTrain = powerTrain;
        this.mileage = mileage;
        this.gearType = gearType;
        this.bikeSize = bikeSize;
        this.motorType = motorType;
        this.model = model;
        this.brand = brand;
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

    public String getGearType() {
        return gearType;
    }

    public void setGearType(String gearType) {
        this.gearType = gearType;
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

    public double getHorizontalInclinationRange() {
        return horizontalInclinationRange;
    }

    public void setHorizontalInclinationRange(double horizontalInclinationRange) {
        this.horizontalInclinationRange = horizontalInclinationRange;
    }

    public double getVerticalInclinationRange() {
        return verticalInclinationRange;
    }

    public void setVerticalInclinationRange(double verticalInclinationRange) {
        this.verticalInclinationRange = verticalInclinationRange;
    }
}
