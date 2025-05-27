package be.kdg.evalebike.controllers.api.dtos;

import be.kdg.evalebike.domain.WorkShop;

import java.util.List;

public record WorkshopOwnerDto (
        long userId,
        String email,
        String firstName,
        String lastName,
        Boolean authorized
){
}
