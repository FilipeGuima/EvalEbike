package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TestReportRepository extends JpaRepository<TestReport, Long> {

    @Query("SELECT tr FROM TestReport tr LEFT JOIN FETCH tr.test t LEFT JOIN FETCH t.components WHERE tr.reportId = :testReportId")
    Optional<TestReport> findByIdWithTestAndComponents(@Param("testReportId") long testReportId);

}
