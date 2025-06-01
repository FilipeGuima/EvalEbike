package be.kdg.evalebike.services;

import be.kdg.evalebike.controllers.mvc.TestController;
import be.kdg.evalebike.domain.Ebike;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.domain.TestStatus;
import be.kdg.evalebike.exceptions.TestBenchCommunicationException;
import be.kdg.evalebike.repositories.EBikeRepository;
import be.kdg.evalebike.repositories.TestRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class TestService {
    private final TestRepository testRepository;
    private final RestTemplate restTemplate;
    private final Logger logger = LoggerFactory.getLogger(TestService.class);
    private final Map<Long, Test> testErrorTests = new HashMap<>();
    private final Map<Long, ErrorDetails> testErrors = new HashMap<>();
    public record ErrorDetails(String message, LocalDateTime date) {}



    public TestService(TestRepository testRepository,  RestTemplate restTemplate) {
        this.testRepository = testRepository;
        this.restTemplate = restTemplate;
    }

    public void updateTestStatus(long testId, TestStatus status){ testRepository.updateTestStatus(testId, status);}

    @Transactional
    public Test addTest(Test test) {
        return testRepository.save(test);
    }

    @Transactional
    public ResponseEntity<String> startTest(long testId, String testName) {

        String apiUrl = "https://testbench.raoul.dev/api/test";
//        String apiUrl = "https://testbench.raoul.dev/api/INVALID"; // force 404 or connection error for exception


        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", "91346abd-bec8-4e08-ab15-99ddb05906d4");
        headers.set("Accept", "application/json");
        headers.set("Content-Type", "application/json");

        Ebike ebike = testRepository.findById(testId).get().geteBike();
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("type", testName);
        requestBody.put("batteryCapacity", ebike.getEbikeModel().getBatteryCapacity());
        requestBody.put("maxSupport", ebike.getEbikeModel().getBatteryMaxSupport());
        requestBody.put("enginePowerMax", ebike.getEbikeModel().getEnginePowerMax());
        requestBody.put("enginePowerNominal", ebike.getEbikeModel().getEnginePowerNominal());
        requestBody.put("engineTorque", ebike.getEbikeModel().getMotorTorque());

        ObjectMapper objectMapper = new ObjectMapper();
        String jsonRequestBody;
        try {
            jsonRequestBody = objectMapper.writeValueAsString(requestBody);
            logger.info("Request body to API: " + jsonRequestBody);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error converting request body to JSON", e);
        }

        HttpEntity<String> requestEntity = new HttpEntity<String>(jsonRequestBody, headers);
        try {
//            return ResponseEntity.ok(""); // empty test Exception
            return restTemplate.exchange(apiUrl, HttpMethod.POST, requestEntity, String.class);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            String statusText = e.getRawStatusCode() + " " + e.getStatusText();
            throw new TestBenchCommunicationException("Test bench API error: " + statusText);
        } catch (Exception e) {
            throw new TestBenchCommunicationException("Unexpected error when contacting test bench", e);
        }
    }

    public String testStatus(String testId) {
        String apiUrl = "https://testbench.raoul.dev/api/test/" + testId;

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", "91346abd-bec8-4e08-ab15-99ddb05906d4");

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(apiUrl, HttpMethod.GET, requestEntity, String.class);

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(response.getBody());
            return jsonNode.get("state").asText(); // Extracts only the "state" value
        } catch (Exception e) {
            throw new RuntimeException("Error processing test status response", e);
        }
    }

    public Test getTest(long testId) {return testRepository.findById(testId).get();}

    public Test getTestWithComponents(long testId) {return testRepository.findByIdWithComponents(testId).get();}

    public void deleteTest(long testId) {testRepository.deleteById(testId);}

    public Optional<Test> getTestWithReport(Long testId) {
        return testRepository.findByIdWithReport(testId);
    }

    public Test getTestById(Long testId) {
        return testRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test not found with id: " + testId));
    }

    public void logTestError(Long testId, String message) {
        Test test = getTest(testId);
        testErrors.put(testId, new ErrorDetails(message, LocalDateTime.now()));
        testErrorTests.put(testId, test);
    }

    public Map<Long, ErrorDetails> getAllTestErrors() {
        return testErrors;
    }


    public Map<Long, Test> getErrorTestMap() {
        Map<Long, Test> errorTests = new HashMap<>();
        for (Long testId : testErrors.keySet()) {
            testRepository.findById(testId).ifPresent(test -> errorTests.put(testId, test));
        }
        return errorTests;
    }

    @Transactional(readOnly = true)
    public Map<Long, Test> getErrorTestsWithBenchAndWorkshop(Set<Long> ids) {
        List<Test> tests = testRepository.findAllWithTestBenchAndWorkshop(new ArrayList<>(ids));
        return tests.stream().collect(Collectors.toMap(Test::getTestID, Function.identity()));
    }


    public Map<Long, Test> getAllTestErrorTests() {
        return testErrorTests;
    }

    public long countErrorsThisMonth() {
        return testErrors.values().stream()
                .filter(error -> error.date().getMonth() == LocalDate.now().getMonth()
                        && error.date().getYear() == LocalDate.now().getYear())
                .count();
    }

    public long countErrorsLastMonth() {
        LocalDate now = LocalDate.now();
        LocalDate lastMonth = now.minusMonths(1);

        return testErrors.values().stream()
                .filter(error -> error.date().getMonth() == lastMonth.getMonth()
                        && error.date().getYear() == lastMonth.getYear())
                .count();
    }


    public List<TestReport> getTestsByBikeId(Long bikeId) {
        return testRepository.getTestsByEBikeId(bikeId);
    }

    public Optional<TestReport> getOptionalTestsByBikeId(Long bikeId) {
        return testRepository.getOptionalTestsByEBikeId(bikeId);
    }

}