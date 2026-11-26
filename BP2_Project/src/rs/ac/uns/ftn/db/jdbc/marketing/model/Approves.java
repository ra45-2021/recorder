package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Approves {
    private Integer partnerId;
    private Integer activityId;

    public Approves() {}
    public Approves(Integer partnerId, Integer activityId) {
        this.partnerId = partnerId;
        this.activityId = activityId;
    }

    public Integer getPartnerId() { return partnerId; }
    public void setPartnerId(Integer partnerId) { this.partnerId = partnerId; }

    public Integer getActivityId() { return activityId; }
    public void setActivityId(Integer activityId) { this.activityId = activityId; }

    @Override
    public String toString() {
        return "Approves [RELATED_PARTNER_ID=" + partnerId + ", RELATED_ACTIVITY_ID=" + activityId + "]";
    }
}
