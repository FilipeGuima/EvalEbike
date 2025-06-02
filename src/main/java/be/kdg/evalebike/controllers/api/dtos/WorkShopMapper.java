package be.kdg.evalebike.controllers.api.dtos;

import be.kdg.evalebike.domain.WorkShop;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = WorkshopOwnerMapper.class)
public interface WorkShopMapper {
    @Mapping(target = "ownerName", expression = "java(workShop.getOwner().getFirstName() + ' ' + workShop.getOwner().getLastName())")    @Mapping(source = "workshopId", target = "id")
    WorkshopResponseDto toWorkshopDto(WorkShop workShop);
}
