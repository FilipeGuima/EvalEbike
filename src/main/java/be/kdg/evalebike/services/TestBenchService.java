package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.repositories.TestBenchRepository;
import org.springframework.stereotype.Service;
import be.kdg.evalebike.domain.WorkShop;

import java.util.List;
import java.util.Optional;

@Service
public class TestBenchService {
    private final TestBenchRepository testBenchRepository;

    public TestBenchService(TestBenchRepository testBenchRepository) {
        this.testBenchRepository = testBenchRepository;
    }

    public List<TestBench> getAllBenches() {
        return testBenchRepository.findAll();
    }

    public Optional<TestBench> getBenchById(Long id) {
        return testBenchRepository.findById(id);
    }

    public List<TestBench> getBenchesActive(BenchStatus benchStatus) {
        return testBenchRepository.findByBenchStatus(benchStatus);
    }

    public List<TestBench> getTestBenchesByWorkshop(WorkShop workshop) {
        return testBenchRepository.findByWorkshop(workshop);
    }

    public List<TestBench> getActiveTestBenchesByWorkshop(WorkShop workshop) {
        return testBenchRepository.findByWorkshopAndBenchStatus(workshop, BenchStatus.ACTIVE);
    }
}
