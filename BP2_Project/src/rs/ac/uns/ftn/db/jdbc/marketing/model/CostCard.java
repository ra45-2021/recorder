package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class CostCard {
    private Integer costCardId;
    private String costType;
    private Integer additionalCostCount;
    private Integer eventActivityId;

    public CostCard() {}
    public CostCard(Integer costCardId, String costType, Integer additionalCostCount, Integer eventActivityId) {
        this.costCardId = costCardId;
        this.costType = costType;
        this.additionalCostCount = additionalCostCount;
        this.eventActivityId = eventActivityId;
    }

    public Integer getCostCardId() { return costCardId; }
    public void setCostCardId(Integer costCardId) { this.costCardId = costCardId; }

    public String getCostType() { return costType; }
    public void setCostType(String costType) { this.costType = costType; }

    public Integer getAdditionalCostCount() { return additionalCostCount; }
    public void setAdditionalCostCount(Integer additionalCostCount) { this.additionalCostCount = additionalCostCount; }

    public Integer getEventActivityId() { return eventActivityId; }
    public void setEventActivityId(Integer eventActivityId) { this.eventActivityId = eventActivityId; }

    @Override
    public String toString() {
        return "CostCard [COST_CARD_ID=" + costCardId + ", COST_TYPE=" + costType + ", ADDITIONAL_COST_COUNT=" + additionalCostCount
                + ", EVENT_ACTIVITY_ID=" + eventActivityId + "]";
    }
}
