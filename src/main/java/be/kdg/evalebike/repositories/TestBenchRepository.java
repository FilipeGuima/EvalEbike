package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.domain.WorkShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestBenchRepository extends JpaRepository<TestBench, Long> {

    @Query("""
       select tb from TestBench tb
       left join fetch tb.workshop workshop
""")
    List<TestBench> findAllWithWorkshop();

    @Query("""
       select tb from TestBench tb
       left join fetch tb.workshop workshop
       where tb.benchStatus = :benchStatus
""")
    List<TestBench> findByBenchStatusWithWorkshop(BenchStatus benchStatus);
    List<TestBench> findByBenchStatus(BenchStatus benchStatus);

    List<TestBench> findByWorkshop(WorkShop workshop);

    @Query("SELECT DISTINCT tb FROM TestBench tb " +
            "LEFT JOIN FETCH tb.workshop w " +
            "LEFT JOIN FETCH tb.testReports " +
            "LEFT JOIN FETCH w.owner o " +
            "WHERE w.workshopId IN :workshopIds")
    List<TestBench> findDetailedByWorkshopIds(@Param("workshopIds") List<Long> workshopIds);

    @Query("""
        SELECT tb FROM TestBench tb
        LEFT JOIN FETCH tb.workshop w
        LEFT JOIN FETCH tb.testReports tr
        LEFT JOIN FETCH tr.technician
        LEFT JOIN FETCH tr.eBike bike
        LEFT JOIN FETCH bike.ebikeModel
        LEFT JOIN FETCH w.owner o
        WHERE tb.serialNumber = :benchSerial
    """)
    Optional<TestBench> findTestBenchWithWorkshopWithReportsWithOwner(Long benchSerial);

    @Query("""
    SELECT tb FROM TestBench  tb 
    LEFT JOIN tb.testReports test
    WHERE test.status = 'FAILED' AND tb.serialNumber IN :benchId
""")
    List<TestReport> findFailedTests(long benchId);
}
