package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Measures {
    private Integer digitalActivityId;
    private Integer metricId;

    public Measures() {}
    public Measures(Integer digitalActivityId, Integer metricId) {
        this.digitalActivityId = digitalActivityId;
        this.metricId = metricId;
    }

    public Integer getDigitalActivityId() { return digitalActivityId; }
    public void setDigitalActivityId(Integer digitalActivityId) { this.digitalActivityId = digitalActivityId; }

    public Integer getMetricId() { return metricId; }
    public void setMetricId(Integer metricId) { this.metricId = metricId; }

    @Override
    public String toString() {
        return "Measures [DIGITAL_ACTIVITY_ID=" + digitalActivityId + ", RELATED_METRIC_ID=" + metricId + "]";
    }
}
