package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EBikeRepository extends JpaRepository<Ebike, Long> {

    List<Ebike> findByCustomer_UserId(Long userId);

    @Query("""
SELECT ebike FROM Ebike ebike
LEFT JOIN FETCH ebike.ebikeModel
LEFT JOIN FETCH ebike.tests
""")
    List<Ebike> findAllByEbikeModelAndTests();

    @Query("""
    select test from Test test
    join fetch test.eBike ebike
    where ebike.ebikeId = :ebikeId
    ORDER BY test.date DESC LIMIT 1
""")
    Optional<Test> findLastTestFromEbike(Long ebikeId);

//    @Query("""
//    SELECT tr FROM TestReport tr
//    JOIN FETCH tr.test t
//    JOIN FETCH t.eBike ebike
//    WHERE ebike.ebikeId = :ebikeId
//    ORDER BY t.date DESC LIMIT 1
//    """)
//    Optional<TestReport> findLastTestReportFromEbike(Long ebikeId);

    @Query("""
    SELECT ebike FROM Ebike ebike
    LEFT JOIN FETCH ebike.ebikeModel
    WHERE ebike.ebikeId = :ebikeId
""")
    Ebike findbyIdWithEBikeModel(Long ebikeId);

    @Query("""
SELECT ebike FROM Ebike ebike
LEFT JOIN FETCH ebike.tests t
LEFT JOIN FETCH t.testReport
""")
    Ebike findByIdWithTests(Long ebikeId);

}
