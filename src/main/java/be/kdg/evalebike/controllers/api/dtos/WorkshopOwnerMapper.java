package be.kdg.evalebike.controllers.api.dtos;
import be.kdg.evalebike.domain.WorkShopOwner;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface WorkshopOwnerMapper {
    WorkshopOwnerDto toWorkshopDto(WorkShopOwner workShopOwner);
}
