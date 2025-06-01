package be.kdg.evalebike.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;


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

    @Override
    void testReport() {
    }

    public List<WorkShop> getWorkShops() {
        return workShops;
    }

    public void setWorkShops(List<WorkShop> workShops) {
        this.workShops = workShops;
    }

    @Override
    void downloadReport() {
    }

   public Object getWorkshop() {
        return workShops;}

    @Override
    public String toString() {
        return getFirstName() + " " + getLastName();
    }
}
