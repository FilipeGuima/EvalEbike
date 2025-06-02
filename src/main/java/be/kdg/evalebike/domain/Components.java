package be.kdg.evalebike.domain;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
public class Components {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Visual Inspection components
    @Enumerated(EnumType.STRING)
    private Condition tyres;
    @Enumerated(EnumType.STRING)
    private Condition bell;
    @Enumerated(EnumType.STRING)
    private Condition crank;
    @Enumerated(EnumType.STRING)
    private Condition electricCabling;
    @Enumerated(EnumType.STRING)
    private Condition frame;
    @Enumerated(EnumType.STRING)
    private Condition handles;
    @Enumerated(EnumType.STRING)
    private Condition chain;
    @Enumerated(EnumType.STRING)
    private Condition pedals;
    @Enumerated(EnumType.STRING)
    private Condition reflectors;
    @Enumerated(EnumType.STRING)
    private Condition brakePads;
    @Enumerated(EnumType.STRING)
    private Condition brakeHandles;
    @Enumerated(EnumType.STRING)
    private Condition brakeCables;
    @Enumerated(EnumType.STRING)
    private Condition brakeDisks;
    @Enumerated(EnumType.STRING)
    private Condition shiftCables;
    @Enumerated(EnumType.STRING)
    private Condition mudguards;
    @Enumerated(EnumType.STRING)
    private Condition handlebar;
    @Enumerated(EnumType.STRING)
    private Condition rearGear;
    @Enumerated(EnumType.STRING)
    private Condition frontGear;
    @Enumerated(EnumType.STRING)
    private Condition spokes;
    @Enumerated(EnumType.STRING)
    private Condition rearSuspension;
    @Enumerated(EnumType.STRING)
    private Condition frontSuspension;
    @Enumerated(EnumType.STRING)
    private Condition saddle;

    // Functional Performance components
    @Enumerated(EnumType.STRING)
    private Condition rearLight;
    @Enumerated(EnumType.STRING)
    private Condition rearBrake;
    @Enumerated(EnumType.STRING)
    private Condition derailleurGears;
    @Enumerated(EnumType.STRING)
    private Condition display;
    @Enumerated(EnumType.STRING)
    private Condition phoneHolder;
    @Enumerated(EnumType.STRING)
    private Condition hubGear;
    @Enumerated(EnumType.STRING)
    private Condition frontLight;
    @Enumerated(EnumType.STRING)
    private Condition frontBrake;
    @Enumerated(EnumType.STRING)
    private Condition saddleSuspension;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Condition getTyres() {
        return tyres;
    }

    public void setTyres(Condition tyres) {
        this.tyres = tyres;
    }

    public Condition getBell() {
        return bell;
    }

    public void setBell(Condition bell) {
        this.bell = bell;
    }

    public Condition getCrank() {
        return crank;
    }

    public void setCrank(Condition crank) {
        this.crank = crank;
    }

    public Condition getElectricCabling() {
        return electricCabling;
    }

    public void setElectricCabling(Condition electricCabling) {
        this.electricCabling = electricCabling;
    }

    public Condition getFrame() {
        return frame;
    }

    public void setFrame(Condition frame) {
        this.frame = frame;
    }

    public Condition getHandles() {
        return handles;
    }

    public void setHandles(Condition handles) {
        this.handles = handles;
    }

    public Condition getChain() {
        return chain;
    }

    public void setChain(Condition chain) {
        this.chain = chain;
    }

    public Condition getPedals() {
        return pedals;
    }

    public void setPedals(Condition pedals) {
        this.pedals = pedals;
    }

    public Condition getReflectors() {
        return reflectors;
    }

    public void setReflectors(Condition reflectors) {
        this.reflectors = reflectors;
    }

    public Condition getBrakePads() {
        return brakePads;
    }

    public void setBrakePads(Condition brakePads) {
        this.brakePads = brakePads;
    }

    public Condition getBrakeHandles() {
        return brakeHandles;
    }

    public void setBrakeHandles(Condition brakeHandles) {
        this.brakeHandles = brakeHandles;
    }

    public Condition getBrakeCables() {
        return brakeCables;
    }

    public void setBrakeCables(Condition brakeCables) {
        this.brakeCables = brakeCables;
    }

    public Condition getBrakeDisks() {
        return brakeDisks;
    }

    public void setBrakeDisks(Condition brakeDisks) {
        this.brakeDisks = brakeDisks;
    }

    public Condition getShiftCables() {
        return shiftCables;
    }

    public void setShiftCables(Condition shiftCables) {
        this.shiftCables = shiftCables;
    }

    public Condition getMudguards() {
        return mudguards;
    }

    public void setMudguards(Condition mudguards) {
        this.mudguards = mudguards;
    }

    public Condition getHandlebar() {
        return handlebar;
    }

    public void setHandlebar(Condition handlebar) {
        this.handlebar = handlebar;
    }

    public Condition getRearGear() {
        return rearGear;
    }

    public void setRearGear(Condition rearGear) {
        this.rearGear = rearGear;
    }

    public Condition getFrontGear() {
        return frontGear;
    }

    public void setFrontGear(Condition frontGear) {
        this.frontGear = frontGear;
    }

    public Condition getSpokes() {
        return spokes;
    }

    public void setSpokes(Condition spokes) {
        this.spokes = spokes;
    }

    public Condition getRearSuspension() {
        return rearSuspension;
    }

    public void setRearSuspension(Condition rearSuspension) {
        this.rearSuspension = rearSuspension;
    }

    public Condition getFrontSuspension() {
        return frontSuspension;
    }

    public void setFrontSuspension(Condition frontSuspension) {
        this.frontSuspension = frontSuspension;
    }

    public Condition getSaddle() {
        return saddle;
    }

    public void setSaddle(Condition saddle) {
        this.saddle = saddle;
    }

    public Condition getRearLight() {
        return rearLight;
    }

    public void setRearLight(Condition rearLight) {
        this.rearLight = rearLight;
    }

    public Condition getRearBrake() {
        return rearBrake;
    }

    public void setRearBrake(Condition rearBrake) {
        this.rearBrake = rearBrake;
    }

    public Condition getDerailleurGears() {
        return derailleurGears;
    }

    public void setDerailleurGears(Condition derailleurGears) {
        this.derailleurGears = derailleurGears;
    }

    public Condition getDisplay() {
        return display;
    }

    public void setDisplay(Condition display) {
        this.display = display;
    }

    public Condition getPhoneHolder() {
        return phoneHolder;
    }

    public void setPhoneHolder(Condition phoneHolder) {
        this.phoneHolder = phoneHolder;
    }

    public Condition getHubGear() {
        return hubGear;
    }

    public void setHubGear(Condition hubGear) {
        this.hubGear = hubGear;
    }

    public Condition getFrontLight() {
        return frontLight;
    }

    public void setFrontLight(Condition frontLight) {
        this.frontLight = frontLight;
    }

    public Condition getFrontBrake() {
        return frontBrake;
    }

    public void setFrontBrake(Condition frontBrake) {
        this.frontBrake = frontBrake;
    }

    public Condition getSaddleSuspension() {
        return saddleSuspension;
    }

    public void setSaddleSuspension(Condition saddleSuspension) {
        this.saddleSuspension = saddleSuspension;
    }
}
