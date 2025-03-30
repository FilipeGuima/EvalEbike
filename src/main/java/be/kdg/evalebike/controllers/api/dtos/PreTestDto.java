package be.kdg.evalebike.controllers.api.dtos;

public class PreTestDto {
    private Long testId;
    private String type;  // Assuming TestType is an enum

    public PreTestDto(Long testId) {
        this.testId = testId;
    }

    public Long testId() {
        return testId;
    }

    public String type() {
        return type;
    }

    // Setter methods if needed
    public void setTestId(Long testId) {
        this.testId = testId;
    }

    public void setType(String type) {
        this.type = type;
    }
}
