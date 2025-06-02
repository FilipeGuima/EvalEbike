package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.TestBench;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.domain.TestStatus;
import be.kdg.evalebike.repositories.BikeEvaluationRepository;
import be.kdg.evalebike.repositories.TestBenchRepository;
import be.kdg.evalebike.repositories.TestReportRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TestReportService {
    private final Logger logger = LoggerFactory.getLogger(TestReportService.class);
    private final RestTemplate restTemplate;
    private final TestService testService;
    private final TestReportRepository reportRepository;
    private final BikeEvaluationRepository bikeEvaluationRepository;
    private final TestBenchService testBenchService;
    private final TestBenchRepository testBenchRepository;

    public TestReportService(RestTemplate restTemplate, TestService testService, TestReportRepository reportRepository, BikeEvaluationRepository bikeEvaluationRepository, TestBenchService testBenchService, TestBenchRepository testBenchRepository) {
        this.restTemplate = restTemplate;
        this.testService = testService;
        this.reportRepository = reportRepository;
        this.bikeEvaluationRepository = bikeEvaluationRepository;
        this.testBenchService = testBenchService;
        this.testBenchRepository = testBenchRepository;
    }

    @Transactional
    public TestReport addTestReport(TestReport report) {return reportRepository.save(report);}

    public TestReport getTestReport(Long testReportId) { return reportRepository.findById(testReportId).get();}

    public TestReport getTestReportWithTestAndComponents(Long testReportId) { return reportRepository.findByIdWithTestAndComponents(testReportId).get();}

    @Transactional
    public ResponseEntity<String> createTestReport(TestReport testReport) {

//        var test = testService.getTestWithReport(testId);
//        logger.info("Test: {}", test.get().getTestID());
////        TestReport testReport = test.get().getTestReport();
        String genId = testReport.getGeneratedId();

        String apiUrl = "https://testbench.raoul.dev/api/test/" + genId + "/report";

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", "91346abd-bec8-4e08-ab15-99ddb05906d4");
        headers.set("Accept", "application/octet-stream");  // Accept binary file

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);
        ResponseEntity<byte[]> response = restTemplate.exchange(apiUrl, HttpMethod.GET, requestEntity, byte[].class);

        if (response.getStatusCode().is2xxSuccessful()) {
            try {
                // Extract filename from Content-Disposition header
                String contentDisposition = response.getHeaders().getFirst(HttpHeaders.CONTENT_DISPOSITION);
                String filename = "test-report.csv"; // Default name if not found

                if (contentDisposition != null && contentDisposition.contains("filename=")) {
                    filename = contentDisposition.split("filename=")[1].replace("\"", "").trim();
                }

                // Get the binary data (byte array) from the response
                byte[] fileData = response.getBody();
//
//                // Save file to disk
//                Path filePath = Paths.get(filename);
//                Files.write(filePath, fileData);
//                System.out.println("File saved: " + filePath.toAbsolutePath());

                // Process CSV
                InputStreamReader reader = new InputStreamReader(new ByteArrayInputStream(fileData));
                Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);


                for (CSVRecord record : records) {
                    BikeEvaluation bikeEvaluation = new BikeEvaluation();

                    bikeEvaluation.setBatteryVoltage(Double.parseDouble(record.get("batteryVoltage")));
                    bikeEvaluation.setBatteryCurrent(Double.parseDouble(record.get("batteryCurrent")));
                    bikeEvaluation.setBatteryCapacity(Double.parseDouble(record.get("batteryCapacity")));
                    bikeEvaluation.setBatteryTemperatureCelsius(Double.parseDouble(record.get("batteryTemperatureCelsius")));
                    bikeEvaluation.setChargeStatus(Integer.parseInt(record.get("chargeStatus")));
                    bikeEvaluation.setAssistanceLevel(Integer.parseInt(record.get("assistanceLevel")));
                    bikeEvaluation.setTorqueCrankNm(Double.parseDouble(record.get("torqueCrankNm")));
                    bikeEvaluation.setBikeWheelSpeedKmh(Double.parseDouble(record.get("bikeWheelSpeedKmh")));
                    bikeEvaluation.setCadenceRpm(Double.parseDouble(record.get("cadanceRpm")));
                    bikeEvaluation.setEngineRpm(Double.parseDouble(record.get("engineRpm")));
                    bikeEvaluation.setEnginePowerWatt(Double.parseDouble(record.get("enginePowerWatt")));
                    bikeEvaluation.setWheelPowerWatt(Double.parseDouble(record.get("wheelPowerWatt")));
                    bikeEvaluation.setRollTorque(Double.parseDouble(record.get("rollTorque")));
                    bikeEvaluation.setLoadCellN(Double.parseDouble(record.get("loadcellN")));
                    bikeEvaluation.setRolHz(Double.parseDouble(record.get("rolHz")));
                    bikeEvaluation.setHorizontalInclination(Double.parseDouble(record.get("horizontalInclination")));
                    bikeEvaluation.setVerticalInclination(Double.parseDouble(record.get("verticalInclination")));
                    bikeEvaluation.setLoadPower(Integer.parseInt(record.get("loadPower")));
                    bikeEvaluation.setStatusPlug(Boolean.parseBoolean(record.get("statusPlug")));
                    bikeEvaluation.setTimeStamp(record.get("timestamp"));

                    bikeEvaluation.setTestReport(testReport);
                    bikeEvaluationRepository.save(bikeEvaluation);
                    testService.updateTestStatus( testReport.getTest().getTestID(), TestStatus.COMPLETED);
                }

                return ResponseEntity.ok("Report saved to database");

            } catch (Exception e) {
                e.printStackTrace();
                return ResponseEntity.internalServerError().body("Error processing report: " + e.getMessage());
            }
        } else {
            return ResponseEntity.status(response.getStatusCode()).body("Failed to retrieve report");
        }
    }

    public Map<String, Long> getTestsPerBench() {
        List<TestReport> reports = reportRepository.findAll();
        return reports.stream()
                .collect(Collectors.groupingBy(
                        r -> {
                            TestBench bench = r.getTest().getTestBench();
                            return bench.getWorkshop().getName() + " " + bench.getSerialNumber();
                        },
                        Collectors.counting()
                ));
    }

    public Map<String, Long> getTestsPerBenchAndId(long workshopOwnerId) {
        List<TestReport> reports = reportRepository.findAllByTest_TestBench_Workshop_Owner_UserId(workshopOwnerId);
        return reports.stream()
                .collect(Collectors.groupingBy(
                        r -> {
                            TestBench bench = r.getTest().getTestBench();
                            return bench.getWorkshop().getName() + " " + bench.getSerialNumber();
                        },
                        Collectors.counting()
                ));
    }

    @Transactional
    public String getTestsPerBenchJson() {
        try {
            Map<String, Long> testsPerBench = getTestsPerBench(); // your existing method
            return new ObjectMapper().writeValueAsString(testsPerBench);
        } catch (JsonProcessingException e) {
            logger.error("Failed to serialize tests per bench", e);
            return "{}";
        }
    }

    @Transactional
    public String getTestsPerBenchAndIdJson(long workshopOwnerId) {
        try {
            Map<String, Long> testsPerBench = getTestsPerBenchAndId(workshopOwnerId); // your existing method
            return new ObjectMapper().writeValueAsString(testsPerBench);
        } catch (JsonProcessingException e) {
            logger.error("Failed to serialize tests per bench", e);
            return "{}";
        }
    }

    public long countProcessedBikesThisMonth() {
        LocalDate start = LocalDate.now().withDayOfMonth(1);
        LocalDate end = LocalDate.now();
        return reportRepository.countDistinctBikesBetween(start, end);
    }

    public long countProcessedBikesLastMonth() {
        LocalDate start = LocalDate.now().minusMonths(1).withDayOfMonth(1);
        LocalDate end = LocalDate.now().withDayOfMonth(1).minusDays(1);
        return reportRepository.countDistinctBikesBetween(start, end);
    }

    public double calculateBikeGrowthPercentage(long currentMonth, long lastMonth) {
        if (lastMonth > 0) {
            return ((currentMonth - lastMonth) * 100.0) / lastMonth;
        } else {
            return 100.0;
        }
    }

    public double calculateUsageGrowthPercentage(long currentMonthUsage, long lastMonthUsage) {
        if (lastMonthUsage == 0 && currentMonthUsage == 0) {
            return 0.0;
        } else if (lastMonthUsage == 0) {
            return 100.0;
        } else {
            return ((currentMonthUsage - lastMonthUsage) * 100.0) / lastMonthUsage;
        }
    }

    public long countAllReports() {
        return reportRepository.count();
    }

    public long countAllReportsForWorkshopOwner(Long workshopOwnerId) {
        return reportRepository.countByTest_TestBench_Workshop_Owner_UserId(workshopOwnerId);
    }

    public long countReportsThisMonth() {
        LocalDate start = LocalDate.now().withDayOfMonth(1);
        LocalDate end = start.plusMonths(1).minusDays(1);
        return reportRepository.countByDateBetween(start, end);
    }

    public long countReportsLastMonth() {
        LocalDate start = LocalDate.now().minusMonths(1).withDayOfMonth(1);
        LocalDate end = start.withDayOfMonth(1).minusDays(1); // End of last month
        return reportRepository.countByDateBetween(start, end);

    }

    public boolean updateComments(Long id, String comments) {
        var testReport = reportRepository.findById(id);
        if(testReport.isEmpty()) {
            return false;
        }
        testReport.get().setComments(comments);
        reportRepository.save(testReport.get());
        return true;

    }

}
