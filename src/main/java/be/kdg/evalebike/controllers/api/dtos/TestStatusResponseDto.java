package be.kdg.evalebike.controllers.api.dtos;

public record TestStatusResponseDto(
        String status,
        long testReportId,
        long testBenchSerialNumber

)

{
}
