package be.kdg.evalebike.controllers.api.dtos;

import java.util.List;

public record CustomerSearchDto (
        String firstName,
        String lastName,
        List<EbikeDto> bikes
)
{
}
