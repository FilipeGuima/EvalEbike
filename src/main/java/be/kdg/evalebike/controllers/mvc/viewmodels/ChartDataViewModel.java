package be.kdg.evalebike.controllers.mvc.viewmodels;

import java.util.Map;

public class ChartDataViewModel {
    private String timestamp;
    private Map<String, Double> values;

    public ChartDataViewModel(String timestamp, Map<String, Double> values) {
        this.timestamp = timestamp;
        this.values = values;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public Map<String, Double> getValues() {
        return values;
    }
}
