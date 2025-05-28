package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.repositories.TestBenchRepository;
import jakarta.transaction.Transactional;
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

    public List<TestBench> getBenchesByStatusandID(BenchStatus benchStatus, Long workshopId) {
        return testBenchRepository.findByBenchStatusAndWorkshop_WorkshopId(benchStatus, workshopId);
    }
    public List<TestBench> getTestBenchesByWorkshop(WorkShop workshop) {
        return testBenchRepository.findByWorkshop(workshop);
    }

    public List<TestBench> getDetailedTestBenchesByWorkshopIds(List<Long> workshopIds) {
        return testBenchRepository.findDetailedByWorkshopIds(workshopIds);
    }

    public List<TestBench> getTestBenchesByWorkshopOwnerId(Long workshopOwnerId) {
        return testBenchRepository.findByWorkshop_Owner_UserId(workshopOwnerId);
    }

    public List<TestBench> getTestBenchesByWorkshopOwnerIdActive(Long workshopOwnerId) {
        return testBenchRepository.findByWorkshop_Owner_UserId_Active(workshopOwnerId);
    }

    public List<TestBench> getActiveTestBenchesByWorkshopIds(List<Long> workshopIds) {
        return testBenchRepository.findDetailedByWorkshopIdsActive(workshopIds);
    }

    public List<TestBench> getNotActiveTestBenchesByWorkshopIds(List<Long> workshopIds) {
        return testBenchRepository.findDetailedByWorkshopIdsNotActive(workshopIds);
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


//    public void rejectBench(long benchId) {
//
//    }

    @Transactional
    public void deleteBench(long benchId) {
        testBenchRepository.deleteById(benchId);
    }

    public List<TestBench> findAllByWorkshopStatusInactive(long workshopId) {
        return testBenchRepository.findAllByWorkshopWorkshopIdAndStatusInactive(workshopId);
    }

}
