package be.kdg.evalebike.controllers.api.dtos;

import be.kdg.evalebike.domain.TestBench;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TestBenchMapper {
    TestBenchResponseDto toDto(TestBench testBench);

}
