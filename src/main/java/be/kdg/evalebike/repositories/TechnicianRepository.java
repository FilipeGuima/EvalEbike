package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import be.kdg.evalebike.domain.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface TechnicianRepository extends JpaRepository<Technician, Long> {
    @Query("""
        select t from Technician t
        left join t.workshop workshop
""")
    List<Technician> findAllWithWorkshop();

    List<Technician> findByWorkshopWorkshopIdIn(List<Long> workshopIds);

    @Query("SELECT u FROM User u JOIN Technician t ON u.userId = t.userId JOIN WorkShop w ON t.workshop.workshopId = w.workshopId WHERE w.workshopId = :workshopId")
    List<Technician> findByWorkshopId(@Param("workshopId") Long workshopId);
}

