package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Pays {
    private Integer fundId;
    private Integer fundBudgetId;
    private Integer activityId;

    public Pays() {}
    public Pays(Integer fundId, Integer fundBudgetId, Integer activityId) {
        this.fundId = fundId; this.fundBudgetId = fundBudgetId; this.activityId = activityId;
    }

    public Integer getFundId() { return fundId; }
    public void setFundId(Integer fundId) { this.fundId = fundId; }
    public Integer getFundBudgetId() { return fundBudgetId; }
    public void setFundBudgetId(Integer fundBudgetId) { this.fundBudgetId = fundBudgetId; }
    public Integer getActivityId() { return activityId; }
    public void setActivityId(Integer activityId) { this.activityId = activityId; }

    @Override
    public String toString() {
        return "Pays [RELATED_FUND_ID=" + fundId + ", FUND_BUDGET_ID=" + fundBudgetId + ", RELATED_ACTIVITY_ID=" + activityId + "]";
    }
}