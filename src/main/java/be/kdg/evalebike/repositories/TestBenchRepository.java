package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.WorkShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestBenchRepository extends JpaRepository<TestBench, Long> {

    List<TestBench> findByBenchStatus(BenchStatus benchStatus);

    List<TestBench> findByWorkshop(WorkShop workshop);

    @Query("SELECT DISTINCT tb FROM TestBench tb " +
            "LEFT JOIN FETCH tb.workshop w " +
            "LEFT JOIN FETCH tb.testReports " +
            "LEFT JOIN FETCH w.owner o " +
            "WHERE w.workshopId IN :workshopIds")
    List<TestBench> findDetailedByWorkshopIds(@Param("workshopIds") List<Long> workshopIds);

}
