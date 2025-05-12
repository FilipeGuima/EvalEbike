package be.kdg.evalebike.controllers.api.dtos;

public record WorkshopResponseDto(
            Long id,
            String name,
            String location,
            String ownerName
    ) {}

