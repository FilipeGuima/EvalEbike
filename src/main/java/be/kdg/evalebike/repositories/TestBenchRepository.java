package be.kdg.evalebike.repositories;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.WorkShop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestBenchRepository extends JpaRepository<TestBench, Long> {

    List<TestBench> findByBenchStatus(BenchStatus benchStatus);

    List<TestBench> findByWorkshop(WorkShop workshop);

    List<TestBench> findByWorkshopAndBenchStatus(WorkShop workshop, BenchStatus benchStatus);
}
