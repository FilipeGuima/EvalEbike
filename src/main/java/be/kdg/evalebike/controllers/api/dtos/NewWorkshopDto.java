package be.kdg.evalebike.controllers.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NewWorkshopDto (
        @NotBlank
        String name,
        @NotBlank
        String location,
        @NotNull
        long ownerId
){
}
