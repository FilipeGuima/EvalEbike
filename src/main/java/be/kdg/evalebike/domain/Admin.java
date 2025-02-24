package be.kdg.evalebike.domain;

public class Admin extends User {

    public Admin(String password, String email, String lastName, String firstName, long userId) {
        super(password, email, lastName, firstName, userId);
    }

    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }
}
