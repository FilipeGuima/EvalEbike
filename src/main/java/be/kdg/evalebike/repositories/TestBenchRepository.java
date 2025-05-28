package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.domain.WorkShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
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

    @Query(value = """
SELECT *
FROM test_bench t
JOIN workshop w  on t.workshop_workshop_id = w.workshop_id
WHERE t.bench_status = :benchStatus AND w.owner_user_id = :workshopWorkshopId;
""", nativeQuery = true)
    List<TestBench> findByBenchStatusAndWorkshop_WorkshopId(BenchStatus benchStatus, Long workshopWorkshopId);

    List<TestBench> findByBenchStatus(BenchStatus benchStatus);

    List<TestBench> findByWorkshop(WorkShop workshop);

    @Query("SELECT tb FROM TestBench tb " +
            "LEFT JOIN FETCH tb.workshop w " +
            "LEFT JOIN FETCH tb.testReports " +
            "LEFT JOIN FETCH w.owner o " +
            "WHERE w.workshopId IN :workshopIds"
            )
    List<TestBench> findDetailedByWorkshopIds(@Param("workshopIds") List<Long> workshopIds);

    @Query("SELECT tb FROM TestBench tb " +
            "LEFT JOIN FETCH tb.workshop w " +
            "LEFT JOIN FETCH tb.testReports " +
            "LEFT JOIN FETCH w.owner o " +
            "WHERE w.workshopId IN :workshopIds and tb.benchStatus = 0"
    )
    List<TestBench> findDetailedByWorkshopIdsActive(@Param("workshopIds") List<Long> workshopIds);

    @Query("SELECT tb FROM TestBench tb " +
            "LEFT JOIN FETCH tb.workshop w " +
            "LEFT JOIN FETCH tb.testReports " +
            "LEFT JOIN FETCH w.owner o " +
            "WHERE w.workshopId IN :workshopIds and tb.benchStatus = 1 "
    )
    List<TestBench> findDetailedByWorkshopIdsNotActive(@Param("workshopIds") List<Long> workshopIds);

    List<TestBench> findByWorkshop_Owner_UserId(Long userId);

    @Query("SELECT tb FROM TestBench tb " +
            "LEFT JOIN FETCH tb.workshop w " +
            "LEFT JOIN FETCH w.owner o " +
            "WHERE o.userId = :userId AND tb.benchStatus = 0")
    List<TestBench> findByWorkshop_Owner_UserId_Active(@Param("userId") Long userId);

    List<TestBench> findTestBenchByWorkshop_Owner_UserId(Long userId);

    @Query("SELECT tb FROM TestBench tb " +
            "JOIN FETCH tb.workshop " +
            "WHERE tb.workshop.workshopId = :workshopId " +
            "AND tb.benchStatus = 1")
    List<TestBench> findAllByWorkshopWorkshopIdAndStatusInactive(@Param("workshopId") long workshopId);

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

    @Modifying
    @Query("UPDATE Test t SET t.technician = NULL WHERE t.technician.userId = :technicianId")
    void setTechnicianNullForTechnician(@Param("technicianId") Long technicianId);
}