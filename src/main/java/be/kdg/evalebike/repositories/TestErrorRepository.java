package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.TestError;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestErrorRepository extends JpaRepository<TestError, Long> {

    @Query("SELECT COUNT(e) FROM TestError e WHERE YEAR(e.date) = :year AND MONTH(e.date) = :month")
    long countByMonth(@Param("year") int year, @Param("month") int month);

    @Query("""
    SELECT e FROM TestError e
    JOIN FETCH e.test t
    JOIN FETCH t.testBench b
    JOIN FETCH b.workshop
    ORDER BY e.date DESC
    """)
    List<TestError> findRecentErrors(Pageable pageable);

    @Query("""
    SELECT e FROM TestError e
    LEFT JOIN FETCH e.test t
    LEFT JOIN FETCH t.testBench tb
    WHERE tb.serialNumber = :testBenchId
""")
    List<TestError> findTestErrorsByTestBench(long testBenchId);


}
