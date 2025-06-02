package be.kdg.evalebike.repositories;

import be.kdg.evalebike.controllers.api.dtos.EbikeCustomerIdDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeDto;
import be.kdg.evalebike.controllers.api.dtos.EbikeIdDto;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EBikeRepository extends JpaRepository<Ebike, Long> {

    List<Ebike> findByCustomer_UserId(Long userId);
    @Query("SELECT e FROM Ebike e JOIN FETCH e.customer")
    List<Ebike> findAllWithCustomers();

    @Query("""
    SELECT DISTINCT e FROM Ebike e
    LEFT JOIN FETCH e.ebikeModel
    LEFT JOIN FETCH e.customer
    LEFT JOIN FETCH e.tests t
    LEFT JOIN FETCH t.testBench
    LEFT JOIN FETCH t.technician
""")
    List<Ebike> findAllByEbikeModel();

    @Query("""
SELECT ebike FROM Ebike ebike
LEFT JOIN FETCH ebike.ebikeModel
LEFT JOIN FETCH ebike.tests
""")
    List<Ebike> findAllByEbikeModelAndTests();

    @Query("""
    select test from Test test
    join fetch test.testBench testBench
    join fetch test.eBike ebike
    join fetch testBench.workshop
    where ebike.ebikeId = :ebikeId
    ORDER BY test.date DESC LIMIT 1
""")
    Optional<Test> findLastTestFromEbike(Long ebikeId);

    @Query("""
    SELECT ebike FROM Ebike ebike
    LEFT JOIN FETCH ebike.ebikeModel
    WHERE ebike.ebikeId = :ebikeId
""")
    Ebike findbyIdWithEBikeModel(Long ebikeId);

    @Query("""
    SELECT DISTINCT t FROM Test t
    JOIN FETCH t.eBike e
    JOIN FETCH e.ebikeModel m
    JOIN FETCH t.technician tech
    JOIN FETCH t.testBench tb
    JOIN tb.workshop w
    JOIN w.owner o
    WHERE o.userId = :ownerId
    AND t.status = 'COMPLETED'
""")
    List<Test> findActiveTestsInOwnerWorkshops(@Param("ownerId") Long ownerId);

    //WORKS BUT WHEN TEST IS MADE USER_ID IS NULL
    @Query("""
SELECT ebike FROM Ebike ebike
LEFT JOIN FETCH ebike.tests t
LEFT JOIN FETCH t.testReport
WHERE ebike.ebikeId = :ebikeId
""")
    Ebike findByIdWithTests(Long ebikeId);

    @Query("""
SELECT e FROM Ebike e
LEFT JOIN FETCH e.ebikeModel em
LEFT JOIN FETCH e.customer cust
LEFT JOIN FETCH e.tests t
LEFT JOIN FETCH t.technician tech
LEFT JOIN FETCH tech.workshop w
WHERE w.workshopId = :workshopId
""")
    long countEbikesByWorkshopOwnerId(@Param("workshopOwnerId") Long workshopOwnerId);


    @Query(value = """
WITH OwnerWorkshops AS (
    -- Step 1: Identify all workshops belonging to the target WorkshopOwnerID
    SELECT
        ws.workshop_id,
        ws.name AS workshop_name,
        ws.owner_user_id
    FROM
        workshop ws
    WHERE
        ws.owner_user_id = :userId -- Replace :TargetWorkshopOwnerID with the actual user_id
),
     TechnicianUserIDs AS (
         -- Step 2: Get user IDs of technicians working in any of the OwnerWorkshops
         SELECT DISTINCT
             t.user_id
         FROM
             technician t
                 JOIN
             OwnerWorkshops ow ON t.workshop_workshop_id = ow.workshop_id
     ),
     CustomersServicedDetails AS (
         -- Step 3: Get customers serviced at an OwnerWorkshop
         SELECT DISTINCT
             eb.customer_user_id
         -- No need for representative_workshop_id if just counting
         FROM
             test t
                 JOIN
             e_bike eb ON t.e_bike_ebike_id = eb.ebike_id
                 JOIN
             technician tech ON t.technician_user_id = tech.user_id
                 JOIN
             OwnerWorkshops ow ON tech.workshop_workshop_id = ow.workshop_id
         -- No GROUP BY needed if we only select distinct customer_user_id
     ),
     UniqueBikeOwnerCandidateIDs AS (
         -- Step 4: Consolidate all unique user IDs whose bikes we are interested in
         SELECT customer_user_id AS user_id FROM CustomersServicedDetails
         UNION
         SELECT :userId AS user_id -- The Workshop Owner themselves
         UNION
         SELECT user_id FROM TechnicianUserIDs -- Technicians working for the Owner
     )
-- Step 5: Main query to count all bikes for these relevant users
SELECT
    COUNT(eb.ebike_id) AS total_relevant_bikes
FROM
    e_bike eb
        INNER JOIN
    UniqueBikeOwnerCandidateIDs ubo_ids ON eb.customer_user_id = ubo_ids.user_id;
""", nativeQuery = true)
    Long countEBikesByUserId(@Param("userId") Long userId);

    @Query(value = """
WITH OwnerWorkshops AS (
    SELECT 
        ws.workshop_id,
        ws.name AS workshop_name,
        ws.owner_user_id
    FROM
        workshop ws
    WHERE
        ws.owner_user_id = :userId
),
    TechnicianUserIDs AS (
        SELECT DISTINCT
            t.user_id
        FROM
            technician t
                JOIN 
            OwnerWorkshops ow ON t.workshop_workshop_id = ow.workshop_id
    ),
    CustomersServicedDetails AS (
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
    ),
    UniqueBikeOwnerCandidateIDs AS (
        SELECT customer_user_id AS user_id FROM CustomersServicedDetails
                                           UNION 
                                           SELECT :userId as user_id 
                                           UNION
                                           SELECT user_id FROM TechnicianUserIDs
    )
SELECT 
    eb.ebike_id,
    ebm.brand,
    ebm.model,
    eb.chassis_number,
    eb.customer_user_id
FROM 
    e_bike eb
        INNER JOIN
    UniqueBikeOwnerCandidateIDs ubo_ids ON eb.customer_user_id = ubo_ids.user_id
        INNER JOIN
    e_bike_model ebm ON eb.ebike_model_ebike_model_id = ebm.ebike_model_id
        ORDER BY
        eb.customer_user_id, eb.ebike_id;
""", nativeQuery = true)
    List<EbikeIdDto> findEbikeByUserId(@Param("userId") Long userId);

    @Query(value = """
WITH OwnerWorkshops AS (
    SELECT 
        ws.workshop_id,
        ws.name AS workshop_name,
        ws.owner_user_id
    FROM
        workshop ws
    WHERE
        ws.owner_user_id = :userId
),
    TechnicianUserIDs AS (
        SELECT DISTINCT
            t.user_id
        FROM
            technician t
                JOIN 
            OwnerWorkshops ow ON t.workshop_workshop_id = ow.workshop_id
    ),
    CustomersServicedDetails AS (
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
    ),
    UniqueBikeOwnerCandidateIDs AS (
        SELECT customer_user_id AS user_id FROM CustomersServicedDetails
                                           UNION 
                                           SELECT :userId as user_id 
                                           UNION
                                           SELECT user_id FROM TechnicianUserIDs
    )
SELECT 
    ebm.brand,
    eb.chassis_number,
    eb.customer_user_id,
    eb.ebike_id,
    ebm.model,
    eb.registration_date
FROM 
    e_bike eb
        INNER JOIN
    UniqueBikeOwnerCandidateIDs ubo_ids ON eb.customer_user_id = ubo_ids.user_id
        INNER JOIN
    e_bike_model ebm ON eb.ebike_model_ebike_model_id = ebm.ebike_model_id
        ORDER BY
        eb.customer_user_id, eb.ebike_id;
""", nativeQuery = true)
    List<EbikeCustomerIdDto> findEbikeByCustomerId(@Param("userId") Long userId);

    @Query("SELECT e FROM Ebike e LEFT JOIN FETCH e.ebikeModel WHERE e.ebikeId = :ebikeId")
    Optional<Ebike> findByIdWithEbikeModel(@Param("ebikeId") Long ebikeId);

    @Query("""
    SELECT e
    FROM Ebike as e
    LEFT JOIN FETCH e.ebikeModel
    LEFT JOIN FETCH e.customer
    LEFT JOIN FETCH e.tests t
    LEFT JOIN FETCH t.testBench
    LEFT JOIN FETCH t.technician tec
    LEFT JOIN FETCH tec.workshop w
    WHERE w.workshopId = :workshopId
""")
    List<Ebike> findAllByEbikeModelByTechnician(Long workshopId);

}