package rs.ac.uns.ftn.db.jdbc.marketing.model;
import java.time.LocalDate;

public class Fund {
    private Integer fundId;
    private Double allocatedCost;
    private LocalDate createdDate;
    private Integer budgetId;

    public Fund() {}
    public Fund(Integer fundId, Double allocatedCost, LocalDate createdDate, Integer budgetId) {
        this.fundId = fundId; this.allocatedCost = allocatedCost; this.createdDate = createdDate; this.budgetId = budgetId;
    }

    public Integer getFundId() { return fundId; }
    public void setFundId(Integer fundId) { this.fundId = fundId; }
    public Double getAllocatedCost() { return allocatedCost; }
    public void setAllocatedCost(Double allocatedCost) { this.allocatedCost = allocatedCost; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    public Integer getBudgetId() { return budgetId; }
    public void setBudgetId(Integer budgetId) { this.budgetId = budgetId; }

    @Override
    public String toString() {
        return "Fund [FUND_ID=" + fundId + ", ALLOCATED_COST=" + allocatedCost + ", CREATED_DATE=" + createdDate + ", PARENT_BUDGET_ID=" + budgetId + "]";
    }
}