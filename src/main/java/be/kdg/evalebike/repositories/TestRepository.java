package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {

    @Query("SELECT t FROM Test t LEFT JOIN FETCH t.testReport WHERE t.testId = :testId")
    Optional<Test> findByIdWithReport(@Param("testId") long testId);

    @Query("SELECT t FROM Test t WHERE t.eBike.ebikeId = :eBikeId")
    Optional<List<Test>> findByEBikeId(@Param("eBikeId") long eBikeId);

}
