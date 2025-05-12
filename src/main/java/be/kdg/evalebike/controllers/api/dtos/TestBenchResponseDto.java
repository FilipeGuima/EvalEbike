package be.kdg.evalebike.controllers.api.dtos;

import be.kdg.evalebike.domain.BenchStatus;
import be.kdg.evalebike.domain.Test;

import java.time.LocalDate;
import java.util.List;

public record TestBenchResponseDto(
        WorkshopDto workshop,
        long serialNumber,
        BenchStatus benchStatus,
        LocalDate creationDate,
        List<Test> testReports
) {
}
