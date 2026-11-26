package rs.ac.uns.ftn.db.jdbc.marketing.dao.impl;

import rs.ac.uns.ftn.db.jdbc.marketing.connection.ConnectionUtil_HikariCP;
import rs.ac.uns.ftn.db.jdbc.marketing.dao.BudgetDAO;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Budget;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BudgetDAOImpl implements BudgetDAO {
    @Override
    public boolean save(Budget e) throws SQLException {
        String sql = "INSERT INTO BUDGET (BUDGET_ID, TOTAL_COST, BUDGET_CATEGORY, CREATED_DATE, RELATED_TIMEFRAME_ID) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getBudgetId());
            ps.setDouble(2, e.getTotalCost());
            ps.setString(3, e.getBudgetCategory());
            ps.setDate(4, e.getCreatedDate() != null ? Date.valueOf(e.getCreatedDate()) : null);
            ps.setInt(5, e.getTimeframeId());
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Budget> findAll() throws SQLException {
        List<Budget> list = new ArrayList<>();
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM BUDGET")) {
            while (rs.next()) {
                list.add(new Budget(rs.getInt("BUDGET_ID"), rs.getDouble("TOTAL_COST"), rs.getString("BUDGET_CATEGORY"),
                        rs.getDate("CREATED_DATE") != null ? rs.getDate("CREATED_DATE").toLocalDate() : null, rs.getInt("RELATED_TIMEFRAME_ID")));
            }
        }
        return list;
    }

    @Override
    public Budget findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM BUDGET WHERE BUDGET_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Budget(rs.getInt("BUDGET_ID"), rs.getDouble("TOTAL_COST"), rs.getString("BUDGET_CATEGORY"),
                            rs.getDate("CREATED_DATE") != null ? rs.getDate("CREATED_DATE").toLocalDate() : null, rs.getInt("RELATED_TIMEFRAME_ID"));
                }
            }
        }
        return null;
    }
}