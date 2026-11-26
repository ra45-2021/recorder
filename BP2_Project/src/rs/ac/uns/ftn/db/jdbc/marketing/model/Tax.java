package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Tax {
    private Integer taxId;
    private String taxCode;

    public Tax() {}
    public Tax(Integer taxId, String taxCode) {
        this.taxId = taxId; this.taxCode = taxCode;
    }

    public Integer getTaxId() { return taxId; }
    public void setTaxId(Integer taxId) { this.taxId = taxId; }
    public String getTaxCode() { return taxCode; }
    public void setTaxCode(String taxCode) { this.taxCode = taxCode; }

    @Override
    public String toString() {
        return "Tax [TAX_ID=" + taxId + ", TAX_CODE=" + taxCode + "]";
    }
}