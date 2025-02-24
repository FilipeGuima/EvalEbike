package be.kdg.evalebike.domain;
import java.util.List;


public class Customer extends User{
    private String address;
    private String phone;
    private List<Ebike> ebikes;

    public Customer(String password, String email, String lastName, String firstName, long userId, String address, String phone, List<Ebike> ebikes) {
        super(password, email, lastName, firstName, userId);
        this.address = address;
        this.phone = phone;
        this.ebikes = ebikes;
    }

    @Override
    void testReport() {

    }

    @Override
    void downloadReport() {

    }
}
