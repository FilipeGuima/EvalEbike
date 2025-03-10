package be.kdg.evalebike.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "technician")
public class Technician extends User{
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
}
