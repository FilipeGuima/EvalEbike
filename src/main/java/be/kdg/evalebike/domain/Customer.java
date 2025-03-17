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

    public Customer(String password, String email, String lastName, String firstName, long userId, String address, String phone, List<Ebike> ebikes) {
        super(password, email, lastName, firstName, userId);
        this.address = address;
        this.phone = phone;
        this.ebikes = ebikes;
    }

    public Customer() {
        super();
    }

    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + getFirstName() + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
