package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BikeEvaluationRepository extends JpaRepository<BikeEvaluation, Long> {

    List<BikeEvaluation> findAllByTestReport(TestReport testReport);
}
