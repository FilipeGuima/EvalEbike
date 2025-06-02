package be.kdg.evalebike.repositories;

import be.kdg.evalebike.controllers.api.dtos.CustomerBikeDTO;
import be.kdg.evalebike.controllers.api.dtos.CustomerDisplayDto;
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

    @Query(value  = """
            Select c.address, e.chassis_number, e.ebike_id,u.email, u.first_name,u.last_name,c. phone,c.user_id
            from customer c
            join users u on u.user_id = c.user_id
            join e_bike  e on c.user_id = e.customer_user_id
            join e_bike_model eb on e.ebike_model_ebike_model_id = eb.ebike_model_id
            join test t on e.ebike_id = t.e_bike_ebike_id
            join test_bench tb on t.test_bench_serial_number = tb.serial_number
            where c.user_id = :userId;
            """, nativeQuery = true)
    List<CustomerBikeDTO> findByIdWithEbikesByCustomer(@Param("userId") Long userId);


    @Query("SELECT COUNT(c.userId) FROM Customer c")
    long countAllCustomersById();


    @Query(value = """
    SELECT DISTINCT
        u.user_id,
        u.first_name,
        u.last_name,
        u.email,
        c.phone
    FROM
        users u
    JOIN
        customer c ON u.user_id = c.user_id
    JOIN
        e_bike eb ON c.user_id = eb.customer_user_id
    JOIN
        test t ON eb.ebike_id = t.e_bike_ebike_id
    JOIN
        workshop w ON w.workshop_id = t.technician_workshop_workshop_id
    WHERE
        w.workshop_id = :workshopId;
""", nativeQuery = true)
    List<CustomerDisplayDto> findAllByWorkshopId(Long workshopId);



    @Query("SELECT c FROM Customer c " +
            "LEFT JOIN FETCH c.ebikes e " +
            "LEFT JOIN FETCH e.ebikeModel " +
            "WHERE c.userId = :id")
    Optional<Customer> findByIdWithEbikesAndEbikeModel(@Param("id") Long id);

    @Query("""
    SELECT DISTINCT c
    FROM Customer c
    JOIN User u ON c.userId = u.userId
    JOIN c.ebikes eb
    JOIN eb.tests t
    WHERE t.technician.userId = :technicianId
    AND (
        LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%'))
        OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%'))
    )
    """)
    Optional<List<Customer>> findAllCustomersByNameByTechnicianId(@Param("technicianId") Long technicianId, @Param("name") String name);


}
