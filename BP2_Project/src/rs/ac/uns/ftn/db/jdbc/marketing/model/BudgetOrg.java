package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class BudgetOrg {
    private Integer budgetId;
    private Integer organizationId;
    private Integer taxId;

    public BudgetOrg() {}
    public BudgetOrg(Integer budgetId, Integer organizationId, Integer taxId) {
        this.budgetId = budgetId; this.organizationId = organizationId; this.taxId = taxId;
    }

    public Integer getBudgetId() { return budgetId; }
    public void setBudgetId(Integer budgetId) { this.budgetId = budgetId; }
    public Integer getOrganizationId() { return organizationId; }
    public void setOrganizationId(Integer organizationId) { this.organizationId = organizationId; }
    public Integer getTaxId() { return taxId; }
    public void setTaxId(Integer taxId) { this.taxId = taxId; }

    @Override
    public String toString() {
        return "BudgetOrg [PARENT_BUDGET_ID=" + budgetId + ", RELATED_ORG_ID=" + organizationId + ", RELATED_TAX_ID=" + taxId + "]";
    }
}