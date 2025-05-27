package be.kdg.evalebike.controllers.api.dtos;

public class EbikeIdDto {
    private Long ebikeId;
    private String brand;
    private String model;
    private String chassisNumber;
    private Long customerUserId;

    public EbikeIdDto(Long ebikeId, String brand, String model, String chassisNumber, Long customerUserId) {
        this.ebikeId = ebikeId;
        this.brand = brand;
        this.model = model;
        this.chassisNumber = chassisNumber;
        this.customerUserId = customerUserId;
    }

    public Long getEbikeId() {
        return ebikeId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public Long getCustomerUserId() {
        return customerUserId;
    }
}