package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.TestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EBikeRepository extends JpaRepository<Ebike, Long> {

    List<Ebike> findByCustomer_UserId(Long userId);

    @Query("""
SELECT ebike FROM Ebike ebike
LEFT JOIN FETCH ebike.ebikeModel        
""")
    List<Ebike> findAllByEbikeModel();

    @Query("""
    select testReport from TestReport testReport
    join fetch testReport.ebike ebike
    where ebike.ebikeId = :ebikeId
    ORDER BY testReport.date DESC LIMIT 1
""")
    Optional<TestReport> findLastTestReportFromEbike(Long ebikeId);

    @Query("""
    SELECT ebike FROM Ebike ebike
    LEFT JOIN FETCH ebike.ebikeModel
    WHERE ebike.ebikeId = :ebikeId
""")
    Ebike findbyIdWithEBikeModel(Long ebikeId);

}
