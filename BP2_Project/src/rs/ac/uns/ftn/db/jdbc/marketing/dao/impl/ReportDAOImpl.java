package rs.ac.uns.ftn.db.jdbc.marketing.dao.impl;

import rs.ac.uns.ftn.db.jdbc.marketing.connection.ConnectionUtil_HikariCP;
import rs.ac.uns.ftn.db.jdbc.marketing.dao.ReportDAO;
import rs.ac.uns.ftn.db.jdbc.marketing.dto.*;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Activity;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDAOImpl implements ReportDAO {

    @Override
    public List<ActivitiesByPartnerDTO> getActivitiesByPartner() throws SQLException {

        String sql =
                "SELECT " +
                        " p.PARTNER_ID AS PARTNER_ID, " +
                        " p.COMPANY_NAME AS COMPANY_NAME, " +
                        " COUNT(a.ACTIVITY_ID) AS ACTIVITY_COUNT, " +
                        " SUM(CASE WHEN a.STATUS = 'PAID' THEN 1 ELSE 0 END) AS PAID_COUNT " +
                        "FROM PARTNER p " +
                        "JOIN ACTIVITY a ON a.RELATED_PARTNER_ID = p.PARTNER_ID " +
                        "GROUP BY p.PARTNER_ID, p.COMPANY_NAME " +
                        "ORDER BY COUNT(a.ACTIVITY_ID) DESC, p.COMPANY_NAME";

        List<ActivitiesByPartnerDTO> results = new ArrayList<>();

        try (Connection con = ConnectionUtil_HikariCP.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new ActivitiesByPartnerDTO(
                        rs.getInt("PARTNER_ID"),
                        rs.getString("COMPANY_NAME"),
                        rs.getInt("ACTIVITY_COUNT"),
                        rs.getInt("PAID_COUNT")
                ));
            }
        }

        return results;
    }

    @Override
    public List<BudgetOrgFundDTO> getBudgetOrgFundReport() throws SQLException {

        String sql =
                "SELECT " +
                        " vd.FISCAL_YEAR AS FISCAL_YEAR, " +
                        " vd.TIMEFRAME_NAME AS TIMEFRAME_NAME, " +
                        " o.REGION AS REGION, " +
                        " o.MARKET AS MARKET, " +
                        " o.COUNTRY AS COUNTRY, " +
                        " b.BUDGET_ID AS BUDGET_ID, " +
                        " b.BUDGET_CATEGORY AS BUDGET_CATEGORY, " +
                        " b.TOTAL_COST AS TOTAL_COST, " +
                        " SUM(NVL(f.ALLOCATED_COST, 0)) AS FUND_TOTAL, " +
                        " COUNT(DISTINCT pl.RELATED_ACTIVITY_ID) AS PAID_ACTIVITY_COUNT " +
                        "FROM BUDGET b " +
                        "LEFT JOIN TIMEFRAME vd ON vd.TIMEFRAME_ID = b.RELATED_TIMEFRAME_ID " +
                        "LEFT JOIN BUDGET_ORG so ON so.PARENT_BUDGET_ID = b.BUDGET_ID " +
                        "LEFT JOIN ORGANIZATION o ON o.ORG_ID = so.RELATED_ORG_ID " +
                        "LEFT JOIN FUND f ON f.PARENT_BUDGET_ID = b.BUDGET_ID " +
                        "LEFT JOIN PAYS pl ON pl.FUND_BUDGET_ID = f.PARENT_BUDGET_ID " +
                        " AND pl.RELATED_FUND_ID = f.FUND_ID " +
                        "WHERE b.CREATED_DATE >= TO_DATE('2024-01-01','YYYY-MM-DD') " +
                        "GROUP BY " +
                        " vd.FISCAL_YEAR, vd.TIMEFRAME_NAME, " +
                        " o.REGION, o.MARKET, o.COUNTRY, " +
                        " b.BUDGET_ID, b.BUDGET_CATEGORY, b.TOTAL_COST " +
                        "HAVING SUM(NVL(f.ALLOCATED_COST, 0)) >= 0 " +
                        "ORDER BY SUM(NVL(f.ALLOCATED_COST, 0)) DESC, b.BUDGET_ID";

        List<BudgetOrgFundDTO> results = new ArrayList<>();

        try (Connection con = ConnectionUtil_HikariCP.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new BudgetOrgFundDTO(
                        rs.getInt("FISCAL_YEAR"),
                        rs.getString("TIMEFRAME_NAME"),
                        rs.getString("REGION"),
                        rs.getString("MARKET"),
                        rs.getString("COUNTRY"),
                        rs.getInt("BUDGET_ID"),
                        rs.getString("BUDGET_CATEGORY"),
                        rs.getDouble("TOTAL_COST"),
                        rs.getDouble("FUND_TOTAL"),
                        rs.getInt("PAID_ACTIVITY_COUNT")
                ));
            }
        }

        return results;
    }

    @Override
    public List<ActivityOverviewDTO> getActivityOverview() throws SQLException {

        String sql =
                "SELECT " +
                        " a.ACTIVITY_ID AS ACTIVITY_ID, " +
                        " a.ACTIVITY_TYPE AS ACTIVITY_TYPE, " +
                        " a.STATUS AS STATUS, " +
                        " p_exec.COMPANY_NAME AS EXECUTING_PARTNER, " +
                        " p_app.COMPANY_NAME AS APPROVING_PARTNER, " +
                        " NVL(ptagg.TRACKING_USERS, '-') AS TRACKING_USERS, " +
                        " COUNT(DISTINCT me.RELATED_METRIC_ID) AS METRIC_COUNT, " +
                        " COUNT(DISTINCT fk.COST_CARD_ID) AS COST_COUNT " +
                        "FROM ACTIVITY a " +
                        "JOIN PARTNER p_exec ON p_exec.PARTNER_ID = a.RELATED_PARTNER_ID " +
                        "LEFT JOIN APPROVES od ON od.RELATED_ACTIVITY_ID = a.ACTIVITY_ID " +
                        "LEFT JOIN PARTNER p_app ON p_app.PARTNER_ID = od.RELATED_PARTNER_ID " +
                        "LEFT JOIN ( " +
                        "   SELECT x.RELATED_ACTIVITY_ID, " +
                        "          LISTAGG(x.FULL_NAME, ', ') WITHIN GROUP (ORDER BY x.USER_ID) AS TRACKING_USERS " +
                        "   FROM ( " +
                        "       SELECT DISTINCT pt.RELATED_ACTIVITY_ID, ik.USER_ID, (ik.FIRST_NAME || ' ' || ik.LAST_NAME) AS FULL_NAME " +
                        "       FROM TRACKS pt " +
                        "       JOIN INTERNAL_USER ik ON ik.USER_ID = pt.RELATED_USER_ID " +
                        "   ) x " +
                        "   GROUP BY x.RELATED_ACTIVITY_ID " +
                        ") ptagg ON ptagg.RELATED_ACTIVITY_ID = a.ACTIVITY_ID " +
                        "LEFT JOIN DIGITAL td ON td.ACTIVITY_ID = a.ACTIVITY_ID " +
                        "LEFT JOIN MEASURES me ON me.DIGITAL_ACTIVITY_ID = td.ACTIVITY_ID " +
                        "LEFT JOIN EVENTS tdog ON tdog.ACTIVITY_ID = a.ACTIVITY_ID " +
                        "LEFT JOIN COST_CARD fk ON fk.EVENT_ACTIVITY_ID = tdog.ACTIVITY_ID " +
                        "WHERE a.CREATED_DATE >= TO_DATE('2024-01-01', 'YYYY-MM-DD') " +
                        "GROUP BY " +
                        " a.ACTIVITY_ID, a.ACTIVITY_TYPE, a.STATUS, " +
                        " p_exec.COMPANY_NAME, p_app.COMPANY_NAME, ptagg.TRACKING_USERS " +
                        "HAVING MAX(CASE WHEN od.RELATED_PARTNER_ID IS NOT NULL THEN 1 ELSE 0 END) = 1 " +
                        "ORDER BY a.ACTIVITY_ID";


        List<ActivityOverviewDTO> results = new ArrayList<>();

        try (Connection con = ConnectionUtil_HikariCP.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new ActivityOverviewDTO(
                        rs.getInt("ACTIVITY_ID"),
                        rs.getString("ACTIVITY_TYPE"),
                        rs.getString("STATUS"),
                        rs.getString("EXECUTING_PARTNER"),
                        rs.getString("APPROVING_PARTNER"),
                        rs.getString("TRACKING_USERS"),
                        rs.getInt("METRIC_COUNT"),
                        rs.getInt("COST_COUNT")
                ));
            }
        }

        return results;
    }
    public boolean createActivityWithPaymentTx(Activity a, int fundId, double amount) throws SQLException {
        Connection con = null;

        try {
            con = ConnectionUtil_HikariCP.getConnection();
            con.setAutoCommit(false);

            if (amount <= 0) {
                con.rollback();
                return false;
            }

            int budgetId;
            String sqlFundBudget =
                    "SELECT PARENT_BUDGET_ID " +
                            "FROM FUND " +
                            "WHERE FUND_ID = ? " +
                            "FOR UPDATE";
            try (PreparedStatement ps = con.prepareStatement(sqlFundBudget)) {
                ps.setInt(1, fundId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        return false; // fund does not exist
                    }
                    budgetId = rs.getInt("PARENT_BUDGET_ID");
                }
            }

            double totalCost;
            String sqlLockBudget =
                    "SELECT NVL(TOTAL_COST, 0) AS TOTAL_COST " +
                            "FROM BUDGET " +
                            "WHERE BUDGET_ID = ? " +
                            "FOR UPDATE";
            try (PreparedStatement ps = con.prepareStatement(sqlLockBudget)) {
                ps.setInt(1, budgetId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        return false; // budget does not exist
                    }
                    totalCost = rs.getDouble("TOTAL_COST");
                }
            }

            String sqlLockFunds =
                    "SELECT FUND_ID " +
                            "FROM FUND " +
                            "WHERE PARENT_BUDGET_ID = ? " +
                            "FOR UPDATE";
            try (PreparedStatement ps = con.prepareStatement(sqlLockFunds)) {
                ps.setInt(1, budgetId);
                ps.executeQuery();
            }

            double fundTotal;
            String sqlFundTotal =
                    "SELECT NVL(SUM(ALLOCATED_COST), 0) AS TOTAL " +
                            "FROM FUND " +
                            "WHERE PARENT_BUDGET_ID = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlFundTotal)) {
                ps.setInt(1, budgetId);
                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    fundTotal = rs.getDouble("TOTAL");
                }
            }

            if (fundTotal + amount > totalCost) {
                con.rollback();
                return false;
            }

            String sqlActivity =
                    "INSERT INTO ACTIVITY (ACTIVITY_ID, STATUS, APPROVAL_DATE, CREATED_DATE, ACTIVITY_TYPE, RELATED_PARTNER_ID) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sqlActivity)) {
                ps.setInt(1, a.getActivityId());
                ps.setString(2, a.getStatus());

                if (a.getApprovalDate() != null) ps.setDate(3, Date.valueOf(a.getApprovalDate()));
                else ps.setNull(3, Types.DATE);

                ps.setDate(4, Date.valueOf(a.getCreatedDate()));
                ps.setString(5, a.getActivityType());
                ps.setInt(6, a.getPartnerId());
                ps.executeUpdate();
            }

            String sqlPays =
                    "INSERT INTO PAYS (RELATED_FUND_ID, FUND_BUDGET_ID, RELATED_ACTIVITY_ID) " +
                            "VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sqlPays)) {
                ps.setInt(1, fundId);
                ps.setInt(2, budgetId);
                ps.setInt(3, a.getActivityId());
                ps.executeUpdate();
            }

            String sqlUpdateFund =
                    "UPDATE FUND " +
                            "SET ALLOCATED_COST = NVL(ALLOCATED_COST, 0) + ? " +
                            "WHERE FUND_ID = ? AND PARENT_BUDGET_ID = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlUpdateFund)) {
                ps.setDouble(1, amount);
                ps.setInt(2, fundId);
                ps.setInt(3, budgetId);

                int updated = ps.executeUpdate();
                if (updated != 1) {
                    con.rollback();
                    return false;
                }
            }

            con.commit();
            return true;

        } catch (SQLException ex) {
            if (con != null) con.rollback();
            System.out.println("TX FAIL: " + ex.getMessage());
            return false;
        } finally {
            if (con != null) {
                try { con.setAutoCommit(true); } catch (SQLException ignored) {}
                try { con.close(); } catch (SQLException ignored) {}
            }
        }
    }

}
