package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BikeEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface BikeEvaluationRepository extends JpaRepository<BikeEvaluation, Long> {
}
