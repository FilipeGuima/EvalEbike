package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

//@Entity
//@Table(name = "technician")
@Entity
@Table(name = "technician")
@PrimaryKeyJoinColumn(name = "userId")
public class Technician extends User{
    @Column(nullable = false)
    private LocalDate trainingDate;
    @ManyToOne
    private WorkShop workshop;

    public Technician(String password, String email, String lastName, String firstName, long userId, LocalDate trainingDate, WorkShop workshop) {
        super(password, email, lastName, firstName, userId);
        this.trainingDate = trainingDate;
        this.workshop = workshop;
    }

    public Technician() {
        super();
    }


    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }

    public WorkShop getWorkshop() {
        return workshop;
    }

    public void setWorkshop(WorkShop workshop) {
        this.workshop = workshop;
    }

    public LocalDate getTrainingDate() {
        return trainingDate;
    }

    public void setTrainingDate(LocalDate trainingDate) {
        this.trainingDate = trainingDate;
    }
}
