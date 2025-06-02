package be.kdg.evalebike.controllers.api.dtos;
import be.kdg.evalebike.domain.Technician;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TechnicianMapper {
    TechnicianDto toTechnicianDto(Technician technician);
}
