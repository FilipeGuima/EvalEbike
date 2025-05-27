package be.kdg.evalebike.controllers.api.dtos;

public record TestReportDto(
        long id,
        String date,
        String status,
        String type
) {
}
