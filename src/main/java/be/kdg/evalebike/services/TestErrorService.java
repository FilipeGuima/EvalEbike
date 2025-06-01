package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestError;
import be.kdg.evalebike.repositories.TestErrorRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

@Service
public class TestErrorService {
    private final TestErrorRepository testErrorRepository;

    public TestErrorService(TestErrorRepository testErrorRepository) {
        this.testErrorRepository = testErrorRepository;
    }

    public void logError(Test test, String message, String exceptionType) {
        TestError error = new TestError(null, message, LocalDateTime.now(), exceptionType, test);
        testErrorRepository.save(error);
    }

    public long countErrorsThisMonth() {
        YearMonth currentMonth = YearMonth.now();
        return testErrorRepository.countByMonth(currentMonth.getYear(), currentMonth.getMonthValue());
    }

    public long countErrorsLastMonth() {
        YearMonth lastMonth = YearMonth.now().minusMonths(1);
        return testErrorRepository.countByMonth(lastMonth.getYear(), lastMonth.getMonthValue());
    }

    public List<TestError> getRecentErrors(int limit) {
        return testErrorRepository.findRecentErrors(PageRequest.of(0, limit));
    }

    public double calculateErrorGrowth(long thisMonth, long lastMonth) {
        if (lastMonth == 0 && thisMonth == 0) {
            return 0.0;
        } else if (lastMonth == 0) {
            return 100.0;
        } else {
            return ((thisMonth - lastMonth) * 100.0) / lastMonth;
        }
    }

    public List<TestError> getErrorsByBench(Long benchId) {
        return testErrorRepository.findTestErrorsByTestBench(benchId);
    }


}
