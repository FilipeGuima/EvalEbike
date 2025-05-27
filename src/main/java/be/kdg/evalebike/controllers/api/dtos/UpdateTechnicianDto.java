package be.kdg.evalebike.controllers.api.dtos;

import java.time.LocalDate;

public record UpdateTechnicianDto(
        long userId,
        LocalDate trainingDate,
        long workshop
) {
}
