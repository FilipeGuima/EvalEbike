package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.domain.Ebike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository <Customer, Long> {

    @Query("SELECT c " +
            "FROM Customer c " +
            "JOIN User u ON c.userId = u.userId " +
            "LEFT JOIN fetch c.ebikes e " +
            "LEFT JOIN FETCH e.ebikeModel " +
            "WHERE (LOWER(u.firstName) LIKE LOWER(CONCAT('%', :firstName, '%')) OR " +
            "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :lastName, '%')))")
    Optional<List<Customer>> findCustomersByFirstNameOrLastNameContainingIgnoreCase(String firstName, String lastName);


    @Query("SELECT c " +
            "FROM Customer c " +
            "JOIN User u ON c.userId = u.userId " +
            "LEFT JOIN fetch c.ebikes e " +
            "LEFT JOIN FETCH e.ebikeModel " +
            "LEFT JOIN FETCH e.tests " +
            "WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :firstName, '%')) OR " +
            "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))")
    Optional<List<Customer>> findCustomersByFirstNameOrLastNameContainingIgnoreCaseWithTests(String firstName, String lastName);

    @Query("SELECT c FROM Customer c LEFT JOIN FETCH c.ebikes WHERE c.userId = :id")
    Optional<Customer> findByIdWithEbikes(@Param("id") Long id);

}
