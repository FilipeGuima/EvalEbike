package be.kdg.evalebike.repositories;


import be.kdg.evalebike.domain.Ebike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EBikeRepository extends JpaRepository<Ebike, Long> {
}
