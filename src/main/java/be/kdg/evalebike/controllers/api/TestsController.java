package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.controllers.api.dtos.PreTestDto;
import be.kdg.evalebike.controllers.api.dtos.TestStatusResponseDto;
import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.domain.TestStatus;
import be.kdg.evalebike.exceptions.EmptyTestResponseException;
import be.kdg.evalebike.exceptions.TestBenchCommunicationException;
import be.kdg.evalebike.services.TestBenchService;
import be.kdg.evalebike.services.TestErrorService;
import be.kdg.evalebike.services.TestReportService;
import be.kdg.evalebike.services.TestService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("api/tests")
public class TestsController {
    private final TestService testService;
    private final TestReportService testReportService;
    private final TestErrorService testErrorService;
    private final TestBenchService testBenchService;

    public TestsController(TestService testService, TestReportService testReportService, TestErrorService testErrorService, TestBenchService testBenchService) {
        this.testService = testService;
        this.testReportService = testReportService;
        this.testErrorService = testErrorService;
        this.testBenchService = testBenchService;
    }

    @PostMapping
    public ResponseEntity<?> startTest(@RequestBody PreTestDto preTestDto) {
        var test = testService.getTestWithTestBench(preTestDto.testId());
        try {
            ResponseEntity<String> response = testService.startTest(preTestDto.testId(), preTestDto.type());

            TestBench testBench = test.getTestBench();
            testBench.setBenchStatus(BenchStatus.ACTIVE);
            testBenchService.saveTestBench(testBench);

            TestReport testReport = new TestReport();
            testReport.setPreTest(test.isPreTest());
            testReport.setDate(LocalDate.now());
            testReport.setType(preTestDto.type());

            String responseBody = response.getBody();

            if (responseBody == null || responseBody.isBlank()) {
                throw new EmptyTestResponseException("No response body was returned");
            }
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            String newTestId = jsonNode.get("id").asText();

            testReport.setGeneratedId(newTestId);
            testReport.setTest(test);
            testReportService.addTestReport(testReport);

            test.setTestReport(testReport);
            testService.addTest(test);
            testService.updateTestStatus(preTestDto.testId(), TestStatus.STARTED);

            return response;
        } catch (EmptyTestResponseException | TestBenchCommunicationException e) {
            testErrorService.logError(test, e.getMessage(), e.getClass().getSimpleName());
            testService.updateTestStatus(preTestDto.testId(), TestStatus.FAILED);
            return ResponseEntity.internalServerError().body("Test failed: " + e.getMessage());

        } catch (Exception e) {
            testErrorService.logError(test, "Unexpected error: " + e.getMessage(), "UnknownException");
            testService.updateTestStatus(preTestDto.testId(), TestStatus.FAILED);
            return ResponseEntity.internalServerError().body("Unexpected error starting test: " + e.getMessage());
        }

    }

    @GetMapping("{id}/status")
    public ResponseEntity<TestStatusResponseDto> getTestStatus(@PathVariable Long id) {
        try {
            var test = testService.getTest(id);
            TestReport testReport = test.getTestReport();

            String testState = testService.testStatus(testReport.getGeneratedId());

            return ResponseEntity.ok(new TestStatusResponseDto(
                    testState,
                    testReport.getReportId(),
                    test.getTestBenchSerialNumber()
            ));

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("{id}/report")
    public ResponseEntity<String> getTestReport(@PathVariable Long id) {
        try{
            var test = testService.getTestWithTestBench(id);
            TestBench testBench = test.getTestBench();
            testBench.setBenchStatus(BenchStatus.INACTIVE);
            testBenchService.saveTestBench(testBench);
            return testReportService.createTestReport(test.getTestReport());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error retrieving test status: " + e.getMessage());

        }
    }

    @PatchMapping("{id}/comments")
    public ResponseEntity<String> updateComments(@PathVariable Long id, @RequestBody String commentsJson) {
        String comments = commentsJson.replaceAll("^\"|\"$", "");

        TestReport testReport = testService.getTestWithReport(id).get().getTestReport();
        if (comments.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Comment must not be empty");
        }
        if(testReportService.updateComments(testReport.getReportId(),comments)){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

