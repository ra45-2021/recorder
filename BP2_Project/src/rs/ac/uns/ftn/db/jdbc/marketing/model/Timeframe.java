package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Timeframe {
    private Integer timeframeId;
    private String timeframeName;
    private Integer fiscalYear;

    public Timeframe() {}
    public Timeframe(Integer timeframeId, String timeframeName, Integer fiscalYear) {
        this.timeframeId = timeframeId; this.timeframeName = timeframeName; this.fiscalYear = fiscalYear;
    }

    public Integer getTimeframeId() { return timeframeId; }
    public void setTimeframeId(Integer timeframeId) { this.timeframeId = timeframeId; }
    public String getTimeframeName() { return timeframeName; }
    public void setTimeframeName(String timeframeName) { this.timeframeName = timeframeName; }
    public Integer getFiscalYear() { return fiscalYear; }
    public void setFiscalYear(Integer fiscalYear) { this.fiscalYear = fiscalYear; }

    @Override
    public String toString() {
        return "Timeframe [TIMEFRAME_ID=" + timeframeId + ", TIMEFRAME_NAME=" + timeframeName + ", FISCAL_YEAR=" + fiscalYear + "]";
    }
}