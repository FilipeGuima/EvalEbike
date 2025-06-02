package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import be.kdg.evalebike.domain.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TechnicianRepository extends JpaRepository<Technician, Long> {
    @Query("""
        select t from Technician t
        left join t.workshop workshop
        order by t.trainingDate desc
""")
    List<Technician> findAllWithWorkshop();

    List<Technician> findByWorkshopWorkshopIdIn(List<Long> workshopIds);

    List<Technician> findByAuthorizedFalse();

    @Query("""
    SELECT t from Technician t
    left join t.workshop workshop
    where t.userId = :id
""")
    Optional<Technician> findByIdWithWorkshop(Long id);
}

