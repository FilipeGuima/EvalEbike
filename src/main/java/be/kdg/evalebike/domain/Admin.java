package be.kdg.evalebike.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "admins")
public class Admin implements Report {

    @Id
    private int userId;

    @MapsId
    @OneToOne
    @JoinColumn(name = "user_Id")
    private UserCredentials userCredentials;
    
    public Admin() {
    }

    public Admin(int userId, UserCredentials userCredentials) {
        this.userId = userId;
        this.userCredentials = userCredentials;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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
