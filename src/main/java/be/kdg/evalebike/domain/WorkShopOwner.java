package be.kdg.evalebike.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "workshopOwner")
public class WorkShopOwner implements Report {
    @Id
    private int userId;
    
    @OneToMany(mappedBy = "owner", orphanRemoval = true)
    private List<WorkShop> workShops;

    @MapsId
    @OneToOne
    @JoinColumn(name = "user_Id")
    private UserCredentials userCredentials;


    public WorkShopOwner() {
    }

    public WorkShopOwner(int userId, List<WorkShop> workShops, UserCredentials userCredentials) {
        this.userId = userId;
        this.workShops = workShops;
        this.userCredentials = userCredentials;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<WorkShop> getWorkShops() {
        return workShops;
    }

    public void setWorkShops(List<WorkShop> workShops) {
        this.workShops = workShops;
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
