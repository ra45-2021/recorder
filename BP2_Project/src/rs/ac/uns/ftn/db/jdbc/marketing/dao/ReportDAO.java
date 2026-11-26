package rs.ac.uns.ftn.db.jdbc.marketing.dao;

import rs.ac.uns.ftn.db.jdbc.marketing.dto.*;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Activity;

import java.sql.SQLException;
import java.util.List;

public interface ReportDAO {
    List<ActivitiesByPartnerDTO> getActivitiesByPartner() throws SQLException;

    List<BudgetOrgFundDTO> getBudgetOrgFundReport() throws SQLException;

    List<ActivityOverviewDTO> getActivityOverview() throws SQLException;

    boolean createActivityWithPaymentTx(Activity a, int fundId, double amount) throws SQLException;

}