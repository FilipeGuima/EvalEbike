package be.kdg.evalebike.repositories;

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
""")
    Ebike findByIdWithTests(Long ebikeId);

}
