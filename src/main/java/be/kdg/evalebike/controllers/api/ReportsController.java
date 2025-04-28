package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.TestReportDto;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.repositories.TestReportRepository;
import be.kdg.evalebike.repositories.TestRepository;
import be.kdg.evalebike.services.TestReportService;
import be.kdg.evalebike.services.TestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
public class ReportsController {
    
    private final TestReportService testReportService;
    private final TestService testService;

    public ReportsController(TestReportService testReportService, TestService testService) {
        this.testReportService = testReportService;
        this.testService = testService;
    }

    @GetMapping("{bikeId}")
    public ResponseEntity<List<TestReportDto>> getReports(@PathVariable long bikeId) {
        Optional<List<Test>> allTests = testService.getAllTest(bikeId);

        if (allTests.isEmpty() || allTests.get().isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Optional<List<TestReport>> allTestReports = testReportService.getAllTestReports(allTests.get());

        if (allTestReports.isEmpty() || allTestReports.get().isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        List<TestReportDto> testReportDtos = allTestReports.get()
                .stream()
                .map(testReport -> new TestReportDto(testReport.getReportId()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(testReportDtos);
        
        //this is good, just make the js now
    }



}
