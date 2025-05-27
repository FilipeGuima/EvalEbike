package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.TestReport;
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
        return testBenchRepository.findAllWithWorkshop();
    }

    public Optional<TestBench> getBenchById(Long id) {
        return testBenchRepository.findById(id);
    }

    public List<TestBench> getBenchesByStatus(BenchStatus benchStatus) {
        return testBenchRepository.findByBenchStatusWithWorkshop(benchStatus);
    }

    public List<TestBench> getTestBenchesByWorkshop(WorkShop workshop) {
        return testBenchRepository.findByWorkshop(workshop);
    }

    public List<TestBench> getDetailedTestBenchesByWorkshopIds(List<Long> workshopIds) {
        return testBenchRepository.findDetailedByWorkshopIds(workshopIds);
    }

    public List<TestBench> getActiveTestBenchesByWorkshopIds(List<Long> workshopIds) {
        return testBenchRepository.findDetailedByWorkshopIds(workshopIds);
    }

    public TestBench saveTestBench(TestBench testBench) {
        return testBenchRepository.save(testBench);
    }

    public void acceptBench(long benchId) {
        TestBench testBench = testBenchRepository.findById(benchId).orElseThrow();
        testBench.setBenchStatus(BenchStatus.INACTIVE);
        testBenchRepository.save(testBench);
    }

    public Optional<TestBench> getBenchWithComponents(long benchId) {return testBenchRepository.findTestBenchWithWorkshopWithReportsWithOwner(benchId);}

    public List<TestReport> getFailedTests(long testBenchId) {return testBenchRepository.findFailedTests(testBenchId);}

}
