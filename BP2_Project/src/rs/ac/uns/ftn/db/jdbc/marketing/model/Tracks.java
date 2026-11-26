package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Tracks {
    private Integer internalUserId;
    private Integer activityId;

    public Tracks() {}
    public Tracks(Integer internalUserId, Integer activityId) {
        this.internalUserId = internalUserId;
        this.activityId = activityId;
    }

    public Integer getInternalUserId() { return internalUserId; }
    public void setInternalUserId(Integer internalUserId) { this.internalUserId = internalUserId; }

    public Integer getActivityId() { return activityId; }
    public void setActivityId(Integer activityId) { this.activityId = activityId; }

    @Override
    public String toString() {
        return "Tracks [RELATED_USER_ID=" + internalUserId + ", RELATED_ACTIVITY_ID=" + activityId + "]";
    }
}
