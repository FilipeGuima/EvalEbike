package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.WorkShopOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkshopOwnerRepository extends JpaRepository<WorkShopOwner, Long> {
    Optional<WorkShopOwner> findByUserId(Long userId);
    @Query("""
    select ws from WorkShopOwner ws
    left join fetch ws.workShops 
    where ws.userId = :id
""")
    Optional<WorkShopOwner> findByIdWithWorkshops(@Param("id") long id);
}
