package be.kdg.evalebike.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ADMIN")
public class Admin implements Report {
    @Id
    private long id;

    @MapsId
    @OneToOne
    private UserCredentials userCredentials;

    // Constructors
    public Admin() {}

    public Admin(UserCredentials userCredentials) {
        this.userCredentials = userCredentials;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public void testReport() {
        
    }

    @Override
    public void downloadReport() {

    }

    @Override
    public String toString() {
        return "Admin{" +
                "userId=" + getId() +
                '}';
    }
}
