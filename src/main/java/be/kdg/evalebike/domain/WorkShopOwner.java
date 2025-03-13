package be.kdg.evalebike.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "workshopOwner")
public class WorkShopOwner extends User {
    @OneToMany(mappedBy = "owner", orphanRemoval = true)
    private List<WorkShop> workShops;

    public WorkShopOwner(String password, String email, String lastName, String firstName, long userId) {
        super(password, email, lastName, firstName, userId);
    }

    public WorkShopOwner() {
        super();
    }


    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }

}
