package be.kdg.evalebike.controllers.mvc.viewmodels;

import be.kdg.evalebike.domain.Test;

import java.util.List;

public record EBikeViewModel(
        long ebikeId,
        String chassisNumber,
        List<Test> testReports,
        String status,
        String brand
){
}
