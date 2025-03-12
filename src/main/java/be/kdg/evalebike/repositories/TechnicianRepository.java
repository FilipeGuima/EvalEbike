package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Technician;
import org.springframework.stereotype.Repository;
import be.kdg.evalebike.domain.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface TechnicianRepository extends JpaRepository<Technician, Long> {
}
