package be.kdg.evalebike.domain;

import java.util.List;

public class WorkShopOwner extends User {

    private List<WorkShop> workShops;

    public WorkShopOwner(String password, String email, String lastName, String firstName, long userId) {
        super(password, email, lastName, firstName, userId);
    }


    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }


}
