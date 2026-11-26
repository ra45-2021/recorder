package rs.ac.uns.ftn.db.jdbc.marketing.service;

import rs.ac.uns.ftn.db.jdbc.marketing.dao.impl.*;
import rs.ac.uns.ftn.db.jdbc.marketing.model.*;
import rs.ac.uns.ftn.db.jdbc.marketing.dto.*;
import java.sql.SQLException;
import java.util.List;

public class MarketingService {
    private ActivityDAOImpl activityDAO = new ActivityDAOImpl();
    private PartnerDAOImpl partnerDAO = new PartnerDAOImpl();
    private BudgetDAOImpl budgetDAO = new BudgetDAOImpl();
    private FundDAOImpl fundDAO = new FundDAOImpl();
    private OrganizationDAOImpl organizationDAO = new OrganizationDAOImpl();
    private ReportDAOImpl reportDAO = new ReportDAOImpl();

    public boolean addActivity(Activity a) throws SQLException { return activityDAO.save(a); }
    public List<Activity> allActivities() throws SQLException { return activityDAO.findAll(); }
    public boolean deleteActivity(int id) throws SQLException { return activityDAO.deleteById(id); }
    public boolean updateActivity(Activity a) throws SQLException { return activityDAO.update(a); }
    public Activity findActivity(int id) throws SQLException { return activityDAO.findById(id); }

    public boolean addPartner(Partner p) throws SQLException { return partnerDAO.save(p); }
    public List<Partner> allPartners() throws SQLException { return partnerDAO.findAll(); }
    public boolean deletePartner(int id) throws SQLException { return partnerDAO.deleteById(id); }

    public List<Budget> allBudgets() throws SQLException { return budgetDAO.findAll(); }
    public List<Fund> allFunds() throws SQLException { return fundDAO.findAll(); }
    public List<Organization> allOrganizations() throws SQLException { return organizationDAO.findAll(); }

    public List<ActivitiesByPartnerDTO> getActivitiesByPartner() throws SQLException {return reportDAO.getActivitiesByPartner();}

    public List<BudgetOrgFundDTO> getBudgetOrgFundReport() throws SQLException {return reportDAO.getBudgetOrgFundReport();}

    public List<ActivityOverviewDTO> getActivityOverview() throws SQLException {return reportDAO.getActivityOverview();}

    public boolean createCompleteActivity(Activity a, int fundId, double amount) throws SQLException {
        return reportDAO.createActivityWithPaymentTx(a, fundId, amount);
    }

}