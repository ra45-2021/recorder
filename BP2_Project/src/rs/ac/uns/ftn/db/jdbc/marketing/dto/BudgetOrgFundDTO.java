package rs.ac.uns.ftn.db.jdbc.marketing.dto;

public class BudgetOrgFundDTO {

    private Integer fiscalYear;
    private String timeframeName;

    private String region;
    private String market;
    private String country;

    private Integer budgetId;
    private String budgetCategory;
    private Double totalCost;

    private Double fundTotal;
    private Integer paidActivityCount;

    public BudgetOrgFundDTO() {}

    public BudgetOrgFundDTO(Integer fiscalYear, String timeframeName,
                            String region, String market, String country,
                            Integer budgetId, String budgetCategory, Double totalCost,
                            Double fundTotal, Integer paidActivityCount) {
        this.fiscalYear = fiscalYear;
        this.timeframeName = timeframeName;
        this.region = region;
        this.market = market;
        this.country = country;
        this.budgetId = budgetId;
        this.budgetCategory = budgetCategory;
        this.totalCost = totalCost;
        this.fundTotal = fundTotal;
        this.paidActivityCount = paidActivityCount;
    }

    public Integer getFiscalYear() { return fiscalYear; }
    public void setFiscalYear(Integer fiscalYear) { this.fiscalYear = fiscalYear; }

    public String getTimeframeName() { return timeframeName; }
    public void setTimeframeName(String timeframeName) { this.timeframeName = timeframeName; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getMarket() { return market; }
    public void setMarket(String market) { this.market = market; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public Integer getBudgetId() { return budgetId; }
    public void setBudgetId(Integer budgetId) { this.budgetId = budgetId; }

    public String getBudgetCategory() { return budgetCategory; }
    public void setBudgetCategory(String budgetCategory) { this.budgetCategory = budgetCategory; }

    public Double getTotalCost() { return totalCost; }
    public void setTotalCost(Double totalCost) { this.totalCost = totalCost; }

    public Double getFundTotal() { return fundTotal; }
    public void setFundTotal(Double fundTotal) { this.fundTotal = fundTotal; }

    public Integer getPaidActivityCount() { return paidActivityCount; }
    public void setPaidActivityCount(Integer paidActivityCount) { this.paidActivityCount = paidActivityCount; }
}
