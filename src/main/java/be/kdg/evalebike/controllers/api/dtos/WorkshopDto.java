package be.kdg.evalebike.controllers.api.dtos;

import be.kdg.evalebike.domain.WorkShopOwner;

public record WorkshopDto (
        String name,
        String location,
        WorkshopOwnerDto ownerId
){
}
