package be.kdg.evalebike.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "TECHNICIAN")
public class Technician implements Report {
    @Id
    private long id;

    @Column(nullable = false)
    private LocalDate trainingDate;

    @ManyToOne
    private WorkShop workshop;

    @MapsId
    @OneToOne
    private UserCredentials userCredentials;

    public Technician() {}

    public Technician(UserCredentials userCredentials, LocalDate trainingDate, WorkShop workshop) {
        this.userCredentials = userCredentials;
        this.trainingDate = trainingDate;
        this.workshop = workshop;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getTrainingDate() {
        return trainingDate;
    }

    public void setTrainingDate(LocalDate trainingDate) {
        this.trainingDate = trainingDate;
    }

    public WorkShop getWorkshop() {
        return workshop;
    }

    public void setWorkshop(WorkShop workshop) {
        this.workshop = workshop;
    }

    public UserCredentials getUserCredentials() {
        return userCredentials;
    }

    public void setUserCredentials(UserCredentials userCredentials) {
        this.userCredentials = userCredentials;
    }

    @Override
    public void testReport() {

    }

    @Override
    public void downloadReport() {
    }

    @Override
    public String toString() {
        return "Technician{" +
                "userId=" + getId() +
                ", trainingDate=" + trainingDate +
                ", workshop=" + workshop +
                '}';
    }
}
