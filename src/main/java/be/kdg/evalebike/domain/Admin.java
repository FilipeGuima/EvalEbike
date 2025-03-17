package be.kdg.evalebike.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

//@Entity
//@Table(name = "admins")
@Entity
@Table(name = "admins")
@PrimaryKeyJoinColumn(name = "userId")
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
