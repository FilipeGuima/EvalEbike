package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.domain.TestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {

    @Query("SELECT t FROM Test t LEFT JOIN FETCH t.testBench WHERE t.testId = :testId")
    Optional<Test> findByIdWithTestBench(@Param("testId") long testId);

    @Query("SELECT t FROM Test t LEFT JOIN FETCH t.testReport WHERE t.testId = :testId")
    Optional<Test> findByIdWithReport(@Param("testId") long testId);

    @Modifying
    @Transactional
    @Query("UPDATE Test t SET t.status = :status WHERE t.testId = :testId")
    void updateTestStatus(@Param("testId") Long testId, @Param("status") TestStatus status);

    @Query("SELECT t FROM Test t JOIN FETCH t.components WHERE t.testId = :testId")
    Optional<Test>  findByIdWithComponents(@Param("testId") Long testId);

    @Query("""
    SELECT tr
    FROM TestReport tr
    JOIN tr.test t
    WHERE t.eBike.ebikeId = :bikeId
""")
    List<TestReport> getTestsByEBikeId(@Param("bikeId") Long bikeId);

    @Query("""
    SELECT tr
    FROM TestReport tr
    JOIN tr.test t
    WHERE t.eBike.ebikeId = :bikeId
""")
    Optional<TestReport> getOptionalTestsByEBikeId(@Param("bikeId") Long bikeId);

    @Query("""
    SELECT t FROM Test t
    JOIN FETCH t.testBench tb
    JOIN FETCH tb.workshop
    WHERE t.testId IN :ids
""")
    List<Test> findAllWithTestBenchAndWorkshop(@Param("ids") List<Long> ids);
}
