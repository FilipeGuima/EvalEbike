package be.kdg.evalebike.domain;
import jakarta.persistence.*;

import java.util.List;


//@Entity
//@Table(name = "customer")
@Entity
@Table(name = "customer")
@PrimaryKeyJoinColumn(name = "userId")
public class Customer extends User{
    @Column(nullable = false)
    private String address;
    @Column(nullable = false, unique = true)
    private String phone;
    @OneToMany(mappedBy = "customer", orphanRemoval = true)
    private List<Ebike> ebikes;

    public Customer(String firstName, String lastName, String emailString, String password) {
        super(firstName, lastName, emailString, password);
    }

    public Customer() {
        super();
    }

    @Override
    void testReport() {

    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    void downloadReport() {

    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

}
