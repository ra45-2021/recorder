package rs.ac.uns.ftn.db.jdbc.marketing.model;

import java.time.LocalDate;

public class Events {
    private Integer activityId;
    private String status;
    private LocalDate approvalDate;
    private LocalDate createdDate;
    private String activityType;
    private Integer partnerId;
    private Integer attendeeCount;
    private String temaDog;

    public Events() {}
    public Events(Integer activityId, String status, LocalDate approvalDate, LocalDate createdDate, String activityType,
                        Integer partnerId, Integer attendeeCount, String temaDog) {
        this.activityId = activityId; this.status = status; this.approvalDate = approvalDate; this.createdDate = createdDate;
        this.activityType = activityType; this.partnerId = partnerId; this.attendeeCount = attendeeCount; this.temaDog = temaDog;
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
    public Integer getAttendeeCount() { return attendeeCount; }
    public void setAttendeeCount(Integer attendeeCount) { this.attendeeCount = attendeeCount; }
    public String getTemaDog() { return temaDog; }
    public void setTemaDog(String temaDog) { this.temaDog = temaDog; }

    @Override
    public String toString() {
        return "Events [ACTIVITY_ID=" + activityId + ", STATUS=" + status + ", ATTENDEE_COUNT=" + attendeeCount + "]";
    }
}
