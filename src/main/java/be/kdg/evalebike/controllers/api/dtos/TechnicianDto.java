package be.kdg.evalebike.controllers.api.dtos;

import java.time.LocalDate;

public record TechnicianDto(
        long userId,
        String email,
        String firstName,
        String lastName,
        LocalDate trainingDate,
        WorkshopDto workshop,
        Boolean authorized
) {
}
