package rs.ac.uns.ftn.db.jdbc.marketing.dto;

public class ActivityOverviewDTO {

    private Integer activityId;
    private String activityType;
    private String status;

    private String executingPartner;
    private String approvingPartner;

    private String trackingUsers;
    private Integer metricCount;
    private Integer costCount;

    public ActivityOverviewDTO() {}

    public ActivityOverviewDTO(Integer activityId, String activityType, String status,
                                String executingPartner, String approvingPartner,
                                String trackingUsers, Integer metricCount, Integer costCount) {
        this.activityId = activityId;
        this.activityType = activityType;
        this.status = status;
        this.executingPartner = executingPartner;
        this.approvingPartner = approvingPartner;
        this.trackingUsers = trackingUsers;
        this.metricCount = metricCount;
        this.costCount = costCount;
    }

    public Integer getActivityId() {
        return activityId;
    }

    public void setActivityId(Integer activityId) {
        this.activityId = activityId;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getExecutingPartner() {
        return executingPartner;
    }

    public void setExecutingPartner(String executingPartner) {
        this.executingPartner = executingPartner;
    }

    public String getApprovingPartner() {
        return approvingPartner;
    }

    public void setApprovingPartner(String approvingPartner) {
        this.approvingPartner = approvingPartner;
    }

    public String getTrackingUsers() {
        return trackingUsers;
    }

    public void setTrackingUsers(String trackingUsers) {
        this.trackingUsers = trackingUsers;
    }

    public Integer getMetricCount() {
        return metricCount;
    }

    public void setMetricCount(Integer metricCount) {
        this.metricCount = metricCount;
    }

    public Integer getCostCount() {
        return costCount;
    }

    public void setCostCount(Integer costCount) {
        this.costCount = costCount;
    }
}
