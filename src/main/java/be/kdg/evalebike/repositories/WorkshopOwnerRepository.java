package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.WorkShopOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkshopOwnerRepository extends JpaRepository<WorkShopOwner, Long> {
    Optional<WorkShopOwner> findByUserId(Long userId);
    @Query("""
    select ws from WorkShopOwner ws
    left join fetch ws.workShops 
    where ws.userId = :id
""")
    Optional<WorkShopOwner> findByIdWithWorkshops(@Param("id") long id);

    @Query(value = """
WITH OwnerWorkshops AS (
    SELECT 
        ws.workshop_id
    FROM 
        workshop ws
    WHERE
        ws.owner_user_id = :userId
),
    CustomerServiceByOwner AS (
        SELECT DISTINCT 
            eb.customer_user_id
        FROM
            test t 
        JOIN 
            e_bike eb ON t.e_bike_ebike_id = eb.ebike_id
        JOIN 
            technician tech ON t.technician_user_id = tech.user_id
        JOIN
        OwnerWorkshops ow ON tech.workshop_workshop_id = ow.workshop_id
    )
SELECT
    count(DISTINCT cso.customer_user_id)
FROM
    CustomerServiceByOwner cso;
""", nativeQuery = true)
    long countCustomersByWorkshopOwnerId(@Param("userId") Long userId);

    List<WorkShopOwner> findByAuthorizedFalse();
}
