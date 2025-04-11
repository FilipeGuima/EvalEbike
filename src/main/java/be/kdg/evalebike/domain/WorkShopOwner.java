package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.util.List;

//@Entity
//@Table(name = "workshopOwner")
@Entity
@Table(name = "workshopOwner")
@PrimaryKeyJoinColumn(name = "userId")
public class WorkShopOwner extends User {
    @OneToMany(mappedBy = "owner", orphanRemoval = true)
    private List<WorkShop> workShops;

    public WorkShopOwner(String firstName, String lastName, String emailString, String password) {
        super(firstName, lastName, emailString, password);
    }

    public WorkShopOwner() {
        super();
    }
//testing

    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }

}
