package be.kdg.evalebike.controllers.api.dtos;

import java.time.LocalDate;

public record NewTestReportDto(
        Long reportId,
        String testBench,
        Boolean preTest,
        String technician,
        String ebike,
        LocalDate date,
        String workShop
) {}