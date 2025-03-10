package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "WORKSHOP_OWNER")
public class WorkShopOwner implements Report {
    
    @Id
    private long id;

    @OneToMany(mappedBy = "owner", orphanRemoval = true)
    private List<WorkShop> workShops;

    @OneToOne
    private UserCredentials userCredentials;

    public WorkShopOwner(long id, List<WorkShop> workShops, UserCredentials userCredentials) {
        this.id = id;
        this.workShops = workShops;
        this.userCredentials = userCredentials;
    }

    public WorkShopOwner() {
    }

    public UserCredentials getUserCredentials() {
        return userCredentials;
    }

    public void setUserCredentials(UserCredentials userCredentials) {
        this.userCredentials = userCredentials;
    }

    public List<WorkShop> getWorkShops() {
        return workShops;
    }

    public void setWorkShops(List<WorkShop> workShops) {
        this.workShops = workShops;
    }

    @Override
    public void testReport() {
        
    }

    @Override
    public void downloadReport() {
    }
}
