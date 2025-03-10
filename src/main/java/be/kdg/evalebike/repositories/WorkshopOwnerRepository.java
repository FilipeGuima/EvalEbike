package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.WorkShopOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkshopOwnerRepository extends JpaRepository<WorkShopOwner, Long> {
}
