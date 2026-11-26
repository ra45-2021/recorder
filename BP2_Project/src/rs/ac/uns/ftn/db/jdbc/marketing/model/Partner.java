package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Partner {
    private Integer partnerId;
    private String companyName;
    private String partnerType;
    private Integer parentPartnerId;

    public Partner() {}
    public Partner(Integer partnerId, String companyName, String partnerType, Integer parentPartnerId) {
        this.partnerId = partnerId; this.companyName = companyName; this.partnerType = partnerType; this.parentPartnerId = parentPartnerId;
    }

    public Integer getPartnerId() { return partnerId; }
    public void setPartnerId(Integer partnerId) { this.partnerId = partnerId; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getPartnerType() { return partnerType; }
    public void setPartnerType(String partnerType) { this.partnerType = partnerType; }
    public Integer getParentPartnerId() { return parentPartnerId; }
    public void setParentPartnerId(Integer parentPartnerId) { this.parentPartnerId = parentPartnerId; }

    @Override
    public String toString() {
        return "Partner [PARTNER_ID=" + partnerId + ", COMPANY_NAME=" + companyName + ", PARTNER_TYPE=" + partnerType + ", RELATED_PARTNER_ID=" + parentPartnerId + "]";
    }
}