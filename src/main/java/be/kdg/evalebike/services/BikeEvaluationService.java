package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.BikeEvaluation;
import be.kdg.evalebike.domain.Test;
import be.kdg.evalebike.domain.TestReport;
import be.kdg.evalebike.repositories.BikeEvaluationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BikeEvaluationService {
    private final BikeEvaluationRepository bikeEvalRepository;
    private final EBikeService bikeService;

    public BikeEvaluationService(BikeEvaluationRepository bikeEvalRepository, EBikeService bikeService) {
        this.bikeEvalRepository = bikeEvalRepository;
        this.bikeService = bikeService;
    }

    public List<BikeEvaluation> getLastBikeEvaluation(long eBikeId) {
        Optional<TestReport> testReport = bikeService.getLastTestReportFromEbike(eBikeId);
        return bikeEvalRepository.findAllByTestReport(testReport.get());
    }
}
