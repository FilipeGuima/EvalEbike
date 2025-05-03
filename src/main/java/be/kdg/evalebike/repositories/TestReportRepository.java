package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface TestReportRepository extends JpaRepository<TestReport, Long> {

    @Query("SELECT COUNT(DISTINCT tr.test.eBike.ebikeId) FROM TestReport tr WHERE tr.date BETWEEN :start AND :end")
    long countDistinctBikesBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    long countByDateBetween(LocalDate start, LocalDate end);



}
