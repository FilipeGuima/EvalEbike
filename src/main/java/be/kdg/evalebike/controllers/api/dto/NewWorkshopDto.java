package be.kdg.evalebike.controllers.api.dto;

public record NewWorkshopDto (
        String name,
        String location,
        Long ownerId
){
}
