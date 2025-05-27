package be.kdg.evalebike.controllers.api.dtos;

public record StartTestDto (
        long eBikeId,
        String type,
        int batteryCapacity,
        int maxSupport,
        int enginePowerMax,
        int enginePowerNominal,
        int engineTorque
)
{ }
