package be.kdg.evalebike.services;


import be.kdg.evalebike.domain.Role;
import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.User;
import be.kdg.evalebike.domain.WorkShopOwner;
import be.kdg.evalebike.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public User addNewUser(String firstName, String lastName, String username, String password, Role role) {
        if (userRepository.existsByEmailIgnoreCase(username)) {
            throw new IllegalArgumentException("Username already taken: " + username);
        }


        String encodedPassword = passwordEncoder.encode(password);

        User user = switch (role) {
            case TECHNICIAN -> new Technician(firstName, lastName, username, encodedPassword);
            case WORKSHOP_OWNER -> new WorkShopOwner(firstName, lastName, username, encodedPassword);
            default -> throw new IllegalArgumentException("Invalid role: " + role);
        };

        return userRepository.save(user);
    }

    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
    }

    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}
