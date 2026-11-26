package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Metric {
    private Integer metricId;
    private Integer accountCount;
    private String measureCriterion;

    public Metric() {}
    public Metric(Integer metricId, Integer accountCount, String measureCriterion) {
        this.metricId = metricId; this.accountCount = accountCount; this.measureCriterion = measureCriterion;
    }

    public Integer getMetricId() { return metricId; }
    public void setMetricId(Integer metricId) { this.metricId = metricId; }
    public Integer getAccountCount() { return accountCount; }
    public void setAccountCount(Integer accountCount) { this.accountCount = accountCount; }
    public String getMeasureCriterion() { return measureCriterion; }
    public void setMeasureCriterion(String measureCriterion) { this.measureCriterion = measureCriterion; }

    @Override
    public String toString() {
        return "Metric [METRIC_ID=" + metricId + ", ACCOUNT_COUNT=" + accountCount + ", MEASURE_CRITERION=" + measureCriterion + "]";
    }
}
