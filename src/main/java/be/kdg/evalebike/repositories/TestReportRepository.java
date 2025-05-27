package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TestReportRepository extends JpaRepository<TestReport, Long> {

    @Query("SELECT tr FROM TestReport tr LEFT JOIN FETCH tr.test t LEFT JOIN FETCH t.components WHERE tr.reportId = :testReportId")
    Optional<TestReport> findByIdWithTestAndComponents(@Param("testReportId") long testReportId);

    @Query("SELECT COUNT(DISTINCT tr.test.eBike.ebikeId) FROM TestReport tr WHERE tr.date BETWEEN :start AND :end")
    long countDistinctBikesBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    long countByDateBetween(LocalDate start, LocalDate end);

    long countByTest_TestBench_Workshop_Owner_UserId(Long workshopOwnerId);

    List<TestReport> findAllByTest_TestBench_Workshop_Owner_UserId(Long workshopOwnerId);
}
