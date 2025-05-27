package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.WorkShop;
import be.kdg.evalebike.domain.WorkShopOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkshopRepository extends JpaRepository<WorkShop, Long> {
    List<WorkShop> findAllByName(String name);

    Optional<List<WorkShop>> findAllByNameContainingIgnoreCase(String name);

    Optional<List<WorkShop>> findAllByOwner(WorkShopOwner owner);


    Optional<List<WorkShop>> findByOwnerUserId(Long ownerUserId);
}
