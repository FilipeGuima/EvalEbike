package be.kdg.evalebike.controllers.api.dtos;

public class CustomerDisplayDto {
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    public CustomerDisplayDto(Long userId, String firstName, String lastName, String email, String phone) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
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

    public Long getUserId() {
        return userId;
    }
}
