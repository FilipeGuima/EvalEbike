package be.kdg.evalebike;

import be.kdg.evalebike.domain.Admin;
import be.kdg.evalebike.domain.User;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestHelper {

    @Autowired
    private UserRepository userRepository;

    public User createAdmin(String firstName, String lastName, String email, String password) {
        var user = new Admin(firstName, lastName, email, password);
        user.setAuthorized(true);
        userRepository.save(user);
        return user;
    }

    public User createWorkshopOwner(String firstName, String lastName, String email, String password) {
        var user = new WorkShopOwner(firstName, lastName, email, password);
        user.setAuthorized(true);
        userRepository.save(user);
        return user;
    }

    public void cleanUp() {
        userRepository.deleteAll();
    }

}
