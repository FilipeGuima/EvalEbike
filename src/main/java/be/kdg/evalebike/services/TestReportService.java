package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.repositories.TestReportRepository;
import org.springframework.stereotype.Service;

@Service
public class TestReportService {
    private final TestReportRepository reportRepository;
    public TestReportService(TestReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public TestReport addTestReport(TestReport report) {return reportRepository.save(report);}
}
