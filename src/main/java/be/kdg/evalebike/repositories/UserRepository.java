package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailIgnoreCase(final String email);

    boolean existsByEmailIgnoreCase(final String email);

//    @Query("SELECT u FROM User u WHERE u.userRole = :role AND u.workshop.id = :workshopId")
//    List<User> findTechniciansByWorkshopId(@Param("role") Role role, @Param("workshopId") Long workshopId);
}
