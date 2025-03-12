package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "technician")
public class Technician implements Report{

    @Id
    private int userId;
    
    @Column(nullable = false)
    private LocalDate trainingDate;
    
    @ManyToOne
    private WorkShop workshop;
    
    @MapsId
    @OneToOne
    @JoinColumn(name = "user_Id")
    private UserCredentials userCredentials;
    

    public Technician() {
    }

    public Technician(int userId, LocalDate trainingDate, WorkShop workshop, UserCredentials userCredentials) {
        this.userId = userId;
        this.trainingDate = trainingDate;
        this.workshop = workshop;
        this.userCredentials = userCredentials;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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
}
