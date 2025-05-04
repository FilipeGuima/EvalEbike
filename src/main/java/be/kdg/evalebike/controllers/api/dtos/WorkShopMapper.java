package be.kdg.evalebike.controllers.api.dtos;

import be.kdg.evalebike.domain.WorkShop;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WorkShopMapper {
    WorkshopResponseDto toWorkshopDto(WorkShop workShop);
}
