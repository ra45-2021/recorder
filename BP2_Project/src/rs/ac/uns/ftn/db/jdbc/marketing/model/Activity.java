package rs.ac.uns.ftn.db.jdbc.marketing.model;
import java.time.LocalDate;

public class Activity {
    private Integer activityId;
    private String status;
    private LocalDate approvalDate;
    private LocalDate createdDate;
    private String activityType;
    private Integer partnerId;

    public Activity() {}
    public Activity(Integer activityId, String status, LocalDate approvalDate, LocalDate createdDate, String activityType, Integer partnerId) {
        this.activityId = activityId; this.status = status; this.approvalDate = approvalDate; this.createdDate = createdDate; this.activityType = activityType; this.partnerId = partnerId;
    }

    public Integer getActivityId() { return activityId; }
    public void setActivityId(Integer activityId) { this.activityId = activityId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getApprovalDate() { return approvalDate; }
    public void setApprovalDate(LocalDate approvalDate) { this.approvalDate = approvalDate; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    public String getActivityType() { return activityType; }
    public void setActivityType(String activityType) { this.activityType = activityType; }
    public Integer getPartnerId() { return partnerId; }
    public void setPartnerId(Integer partnerId) { this.partnerId = partnerId; }

    @Override
    public String toString() {
        return "Activity [ACTIVITY_ID=" + activityId + ", STATUS=" + status + ", APPROVAL_DATE=" + approvalDate + ", CREATED_DATE=" + createdDate + ", ACTIVITY_TYPE=" + activityType + ", RELATED_PARTNER_ID=" + partnerId + "]";
    }
}