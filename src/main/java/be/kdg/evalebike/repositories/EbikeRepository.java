package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Ebike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EbikeRepository extends JpaRepository<Ebike, Long> {


    List<Ebike> findByCustomer_UserId(Long userId);

    @Query("""
SELECT ebike FROM Ebike ebike
LEFT JOIN FETCH ebike.ebikeModel        
""")
    List<Ebike> findAllByEbikeModel();

    @Query("""
    SELECT ebike FROM Ebike ebike
    LEFT JOIN FETCH ebike.ebikeModel
    WHERE ebike.ebikeId = :ebikeId
""")
    Ebike findbyIdWithEBikeModel(Long ebikeId);

}
