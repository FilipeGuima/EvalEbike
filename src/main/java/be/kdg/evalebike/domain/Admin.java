package be.kdg.evalebike.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "admins")
public class Admin extends User {

    public Admin(String password, String email, String lastName, String firstName, long userId) {
        super(password, email, lastName, firstName, userId);
    }

    public Admin() {
        super();
    }

    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }
}
