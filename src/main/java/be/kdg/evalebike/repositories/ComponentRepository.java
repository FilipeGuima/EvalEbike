package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Components;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComponentRepository extends JpaRepository<Components, Long> {
}
