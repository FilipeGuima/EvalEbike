package be.kdg.evalebike.controllers.api.dtos;

public class CustomerBikeDTO {
    private Long userId;
    private Long ebikeId;
    private String chassisNumber;
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String phone;

    public CustomerBikeDTO(String address, String chassisNumber, Long ebikeId, String email, String firstName, String lastName, String phone, Long userId) {
        this.address = address;
        this.chassisNumber = chassisNumber;
        this.ebikeId = ebikeId;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.userId = userId;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public Long getUserId() { return userId; }

    public Long getEbikeId() { return ebikeId; }

    public String getChassisNumber() { return chassisNumber; }
}