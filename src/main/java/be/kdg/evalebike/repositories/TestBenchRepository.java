package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestBenchRepository extends JpaRepository<TestBench, Long> {

    @Query("""
       select tb from TestBench tb
       left join fetch tb.workshop workshop
""")
    List<TestBench> findAllWithWorkshop();

    @Query("""
       select tb from TestBench tb
       left join fetch tb.workshop workshop
       where tb.benchStatus = :benchStatus
""")
    List<TestBench> findByBenchStatusWithWorkshop(BenchStatus benchStatus);
}
