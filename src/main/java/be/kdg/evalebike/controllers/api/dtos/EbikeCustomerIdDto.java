package be.kdg.evalebike.controllers.api.dtos;

import java.sql.Date;
import java.time.LocalDate;

public class EbikeCustomerIdDto {
    private Long ebikeId;
    private String brand;
    private String model;
    private String chassisNumber;
    private Long customerUserId;
    private LocalDate registrationDate;

    public EbikeCustomerIdDto(String brand, String chassisNumber, Long customerUserId, Long ebikeId, String model, Date registrationDateFromDb) {
        this.brand = brand;
        this.chassisNumber = chassisNumber;
        this.customerUserId = customerUserId;
        this.ebikeId = ebikeId;
        this.model = model;
        this.registrationDate = registrationDateFromDb.toLocalDate();
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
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

