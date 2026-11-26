package rs.ac.uns.ftn.db.jdbc.marketing.model;
import java.time.LocalDate;

public class Budget {
    private Integer budgetId;
    private Double totalCost;
    private String budgetCategory;
    private LocalDate createdDate;
    private Integer timeframeId;

    public Budget() {}
    public Budget(Integer budgetId, Double totalCost, String budgetCategory, LocalDate createdDate, Integer timeframeId) {
        this.budgetId = budgetId; this.totalCost = totalCost; this.budgetCategory = budgetCategory; this.createdDate = createdDate; this.timeframeId = timeframeId;
    }

    public Integer getBudgetId() { return budgetId; }
    public void setBudgetId(Integer budgetId) { this.budgetId = budgetId; }
    public Double getTotalCost() { return totalCost; }
    public void setTotalCost(Double totalCost) { this.totalCost = totalCost; }
    public String getBudgetCategory() { return budgetCategory; }
    public void setBudgetCategory(String budgetCategory) { this.budgetCategory = budgetCategory; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
    public Integer getTimeframeId() { return timeframeId; }
    public void setTimeframeId(Integer timeframeId) { this.timeframeId = timeframeId; }

    @Override
    public String toString() {
        return "Budget [BUDGET_ID=" + budgetId + ", TOTAL_COST=" + totalCost + ", BUDGET_CATEGORY=" + budgetCategory + ", CREATED_DATE=" + createdDate + ", RELATED_TIMEFRAME_ID=" + timeframeId + "]";
    }
}