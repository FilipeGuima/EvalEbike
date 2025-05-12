package be.kdg.evalebike.controllers.api.dtos;

public class PreTestDto {
    private Long testId;
    private String type;
    private Long bikeId;

    public PreTestDto(Long testId, Long bikeId) {
        this.bikeId = bikeId;
        this.testId = testId;
    }

    public Long testId() {
        return testId;
    }

    public String type() {
        return type;
    }

    public Long bikeId() {return bikeId;}

    public void setTestId(Long testId) {
        this.testId = testId;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setBikeId(Long bikeId) {this.bikeId = bikeId;}

}
