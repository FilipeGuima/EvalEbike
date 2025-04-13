package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.WorkShopOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WorkshopOwnerRepository extends JpaRepository<WorkShopOwner, Long> {
    Optional<WorkShopOwner> findByUserId(Long userId);
}
