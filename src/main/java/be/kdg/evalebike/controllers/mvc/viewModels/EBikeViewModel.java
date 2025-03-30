package be.kdg.evalebike.controllers.mvc.viewModels;

import be.kdg.evalebike.domain.TestReport;

import java.util.List;

public record EBikeViewModel(
        long ebikeId,
        String chassisNumber,
        List<TestReport> testReports
){
}
