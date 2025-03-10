package be.kdg.evalebike.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "CUSTOMER")
public class Customer implements Report{

    @Id
    private Long id;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false, unique = true)
    private String phone;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ebike> ebikes;

    @MapsId
    @OneToOne
    private UserCredentials userCredentials;

    public Customer() {
    }

    public Customer(UserCredentials userCredentials, String address, String phone, List<Ebike> ebikes) {
        this.userCredentials = userCredentials;
        this.address = address;
        this.phone = phone;
        this.ebikes = ebikes;
    }

    public UserCredentials getUserCredentials() {
        return userCredentials;
    }

    public void setUserCredentials(UserCredentials userCredentials) {
        this.userCredentials = userCredentials;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    @Override
    public void testReport() {
        
    }

    @Override
    public void downloadReport() {

    }


    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                ", ebikes=" + ebikes +
                ", userCredentials=" + userCredentials +
                '}';
    }
}
