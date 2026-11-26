package rs.ac.uns.ftn.db.jdbc.marketing.model;

import java.time.LocalDate;

public class Digital {
    private Integer activityId;
    private String status;
    private LocalDate approvalDate;
    private LocalDate createdDate;
    private String activityType;
    private Integer partnerId;
    private String ciljPubl;
    private String mediaType;

    public Digital() {}
    public Digital(Integer activityId, String status, LocalDate approvalDate, LocalDate createdDate, String activityType,
                        Integer partnerId, String ciljPubl, String mediaType) {
        this.activityId = activityId; this.status = status; this.approvalDate = approvalDate; this.createdDate = createdDate;
        this.activityType = activityType; this.partnerId = partnerId; this.ciljPubl = ciljPubl; this.mediaType = mediaType;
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
    public String getCiljPubl() { return ciljPubl; }
    public void setCiljPubl(String ciljPubl) { this.ciljPubl = ciljPubl; }
    public String getMediaType() { return mediaType; }
    public void setMediaType(String mediaType) { this.mediaType = mediaType; }

    @Override
    public String toString() {
        return "Digital [ACTIVITY_ID=" + activityId + ", STATUS=" + status + ", MEDIA_TYPE=" + mediaType + "]";
    }
}
