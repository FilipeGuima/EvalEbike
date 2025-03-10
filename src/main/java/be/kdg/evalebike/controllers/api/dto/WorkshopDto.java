package be.kdg.evalebike.controllers.api.dto;

import be.kdg.evalebike.domain.WorkShopOwner;

public record WorkshopDto (
        String name,
        String location,
        WorkShopOwner ownerId
){
}
