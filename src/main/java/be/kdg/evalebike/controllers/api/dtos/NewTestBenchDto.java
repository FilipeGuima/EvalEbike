package be.kdg.evalebike.controllers.api.dtos;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record NewTestBenchDto(
        @NotNull
        LocalDate creationDate,
        @NotNull
        long workshopId
) {
}
