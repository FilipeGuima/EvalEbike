package be.kdg.evalebike.domain;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Embeddable
public class BikeEvaluationId implements Serializable {
    private Long bikeEvaluationID;
    private LocalDateTime dateTime;

    public BikeEvaluationId() {}

    public BikeEvaluationId(Long bikeEvaluationID, LocalDateTime dateTime) {
        this.bikeEvaluationID = bikeEvaluationID;
        this.dateTime = dateTime;
    }

    public Long getBikeEvaluationID() {
        return bikeEvaluationID;
    }

    public void setBikeEvaluationID(Long bikeEvaluationID) {
        this.bikeEvaluationID = bikeEvaluationID;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BikeEvaluationId that = (BikeEvaluationId) o;
        return Objects.equals(bikeEvaluationID, that.bikeEvaluationID) &&
                Objects.equals(dateTime, that.dateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bikeEvaluationID, dateTime);
    }
}
