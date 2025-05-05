package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.domain.TestStatus;
import be.kdg.evalebike.repositories.BikeEvaluationRepository;
import be.kdg.evalebike.repositories.TestReportRepository;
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

@Service
public class TestReportService {
    private final Logger logger = LoggerFactory.getLogger(TestReportService.class);
    private final RestTemplate restTemplate;
    private final TestService testService;
    private final TestReportRepository reportRepository;
    private final BikeEvaluationRepository bikeEvaluationRepository;

    public TestReportService(RestTemplate restTemplate, TestService testService, TestReportRepository reportRepository, BikeEvaluationRepository bikeEvaluationRepository) {
        this.restTemplate = restTemplate;
        this.testService = testService;
        this.reportRepository = reportRepository;
        this.bikeEvaluationRepository = bikeEvaluationRepository;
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

                return ResponseEntity.ok("Report saved successfully as " + filename);

            } catch (Exception e) {
                e.printStackTrace();
                return ResponseEntity.internalServerError().body("Error processing report: " + e.getMessage());
            }
        } else {
            return ResponseEntity.status(response.getStatusCode()).body("Failed to retrieve report");
        }
    }


}
