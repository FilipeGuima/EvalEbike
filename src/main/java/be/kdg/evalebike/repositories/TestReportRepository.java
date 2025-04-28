package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TestReportRepository extends JpaRepository<TestReport, Integer> {
    Optional<List<TestReport>> findAllByTestIn(List<Test> allTests);

}
