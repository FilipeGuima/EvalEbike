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
                      String gear, String bikeSize, String motorType,String model, String brand ) {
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
    }

    public EbikeModel() {

    }

    public long getEbikeModelId() { return ebikeModelId; }
    public void setEbikeModelId(long ebikeModelId) { this.ebikeModelId = ebikeModelId; }

    public List<Ebike> getEbikes() { return ebikes; }
    public void setEbikes(List<Ebike> ebikes) { this.ebikes = ebikes; }
}
