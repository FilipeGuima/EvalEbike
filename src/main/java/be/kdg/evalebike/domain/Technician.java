package be.kdg.evalebike.domain;

import java.time.LocalDate;

public class Technician extends User{
    private LocalDate trainingDate;
    private WorkShop workshop;

    public Technician(String password, String email, String lastName, String firstName, long userId, LocalDate trainingDate, WorkShop workshop) {
        super(password, email, lastName, firstName, userId);
        this.trainingDate = trainingDate;
        this.workshop = workshop;
    }


    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }
}
