package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {

    @Query("SELECT t FROM Test t LEFT JOIN FETCH t.testReport WHERE t.testId = :testId")
    Optional<Test> findByIdWithReport(@Param("testId") long testId);

    @Modifying
    @Transactional
    @Query("UPDATE Test t SET t.status = :status WHERE t.testId = :testId")
    void updateTestStatus(@Param("testId") Long testId, @Param("status") TestStatus status);

    @Query("""
    SELECT t FROM Test t
    JOIN FETCH t.technician tech
    JOIN FETCH t.testBench bench
    LEFT JOIN FETCH t.testReport report
    ORDER BY t.date DESC
""")
    List<Test> findAllWithDetails();

    @Query("""
    SELECT t FROM Test t
    JOIN FETCH t.technician tech
    JOIN FETCH t.testBench bench
    JOIN FETCH bench.workshop ws
    LEFT JOIN FETCH t.testReport report
    WHERE (LOWER(ws.name) LIKE LOWER(CONCAT('%', :workshop, '%')) OR :workshop IS NULL)
      AND ((LOWER(tech.firstName) LIKE LOWER(CONCAT('%', :technician, '%')) OR 
            LOWER(tech.lastName) LIKE LOWER(CONCAT('%', :technician, '%'))) OR :technician IS NULL)
      AND t.date >= :startDate AND t.date <= :endDate
    ORDER BY t.date DESC
""")
    List<Test> findByFilters(
            @Param("workshop") String workshop,
            @Param("technician") String technician,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

}

