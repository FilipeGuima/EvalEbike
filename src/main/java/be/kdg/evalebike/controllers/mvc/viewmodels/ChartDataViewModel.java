package be.kdg.evalebike.controllers.mvc.viewmodels;

import java.util.List;
import java.util.Map;

public class ChartDataViewModel {
    private String timestamp;
    private Map<String, Double> values;
    private List<String> measurementTypes;

    public ChartDataViewModel(String timestamp, Map<String, Double> values, List<String> measurementTypes) {
        this.timestamp = timestamp;
        this.values = values;
        this.measurementTypes = measurementTypes;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public Map<String, Double> getValues() {
        return values;
    }

    public List<String> getMeasurementTypes() {
        return measurementTypes;
    }

    public void setMeasurementTypes(List<String> measurementTypes) {
        this.measurementTypes = measurementTypes;
    }
}
