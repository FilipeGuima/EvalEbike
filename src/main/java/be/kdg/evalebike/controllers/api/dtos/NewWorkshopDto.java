package be.kdg.evalebike.controllers.api.dtos;

public record NewWorkshopDto (
        String name,
        String location,
        Long ownerId
){
}
