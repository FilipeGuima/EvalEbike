package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Customer;
import be.kdg.evalebike.domain.Ebike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository <Customer, Long> {

    Optional<List<Customer>> findCustomersByFirstNameOrLastNameContainingIgnoreCase(String firstName, String lastName);

}
