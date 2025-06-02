package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Set;

//@Entity
//@Table(name = "technician")
@Entity
@Table(name = "technician")
@PrimaryKeyJoinColumn(name = "userId")
public class Technician extends User{
    @Column
    private LocalDate trainingDate;
    @ManyToOne
    private WorkShop workshop;

    public Technician(String firstName, String lastName, String emailString, String password) {
        super(firstName, lastName, emailString, password);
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

    public Set<TestBench> getTests() {
        return Set.of();
    }
}
