package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailIgnoreCase(final String email);
    
    boolean existsByEmailIgnoreCase(final String email);
}
