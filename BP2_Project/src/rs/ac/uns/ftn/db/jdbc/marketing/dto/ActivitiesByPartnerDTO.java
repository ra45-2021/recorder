package rs.ac.uns.ftn.db.jdbc.marketing.dto;

public class ActivitiesByPartnerDTO {

    private Integer partnerId;
    private String companyName;
    private Integer activityCount;
    private Integer paidCount;

    public ActivitiesByPartnerDTO() {}

    public ActivitiesByPartnerDTO(Integer partnerId, String companyName,
                                   Integer activityCount, Integer paidCount) {
        this.partnerId = partnerId;
        this.companyName = companyName;
        this.activityCount = activityCount;
        this.paidCount = paidCount;
    }

    public Integer getPartnerId() { return partnerId; }
    public void setPartnerId(Integer partnerId) { this.partnerId = partnerId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public Integer getActivityCount() { return activityCount; }
    public void setActivityCount(Integer activityCount) { this.activityCount = activityCount; }

    public Integer getPaidCount() { return paidCount; }
    public void setPaidCount(Integer paidCount) { this.paidCount = paidCount; }
}
