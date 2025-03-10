package be.kdg.evalebike.domain;
import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name = "customer")
public class Customer implements Report{
    @Id
    private int userId;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false, unique = true)
    private String phone;

    @OneToMany(mappedBy = "customer", orphanRemoval = true)
    private List<Ebike> ebikes;

    @MapsId
    @OneToOne
    @JoinColumn(name = "user_Id")
    private UserCredentials userCredentials;
    
    
    public Customer() {
    }

    public Customer(int userId, String address, String phone, List<Ebike> ebikes, UserCredentials userCredentials) {
        this.userId = userId;
        this.address = address;
        this.phone = phone;
        this.ebikes = ebikes;
        this.userCredentials = userCredentials;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Ebike> getEbikes() {
        return ebikes;
    }

    public void setEbikes(List<Ebike> ebikes) {
        this.ebikes = ebikes;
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
