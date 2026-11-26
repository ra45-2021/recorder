package rs.ac.uns.ftn.db.jdbc.marketing.model;

public class Organization {
    private Integer orgId;
    private String region;
    private String market;
    private String country;

    public Organization() {}
    public Organization(Integer orgId, String region, String market, String country) {
        this.orgId = orgId; this.region = region; this.market = market; this.country = country;
    }

    public Integer getOrgId() { return orgId; }
    public void setOrgId(Integer orgId) { this.orgId = orgId; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getMarket() { return market; }
    public void setMarket(String market) { this.market = market; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    @Override
    public String toString() {
        return "Organization [ORG_ID=" + orgId + ", REGION=" + region + ", MARKET=" + market + ", COUNTRY=" + country + "]";
    }
}