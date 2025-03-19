package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.repositories.TestRepository;
import org.springframework.stereotype.Service;

@Service
public class TestService {
    private final TestRepository testRepository;

    public TestService(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    public Test addTest(Test test) {
        return testRepository.save(test);
    }
}
