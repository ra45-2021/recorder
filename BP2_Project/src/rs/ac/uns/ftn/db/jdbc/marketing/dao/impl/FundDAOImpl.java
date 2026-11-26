package rs.ac.uns.ftn.db.jdbc.marketing.dao.impl;

import rs.ac.uns.ftn.db.jdbc.marketing.connection.ConnectionUtil_HikariCP;
import rs.ac.uns.ftn.db.jdbc.marketing.dao.FundDAO;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Fund;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FundDAOImpl implements FundDAO {
    @Override
    public boolean save(Fund e) throws SQLException {
        String sql = "INSERT INTO FUND (FUND_ID, ALLOCATED_COST, CREATED_DATE, PARENT_BUDGET_ID) VALUES (?, ?, ?, ?)";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getFundId());
            ps.setDouble(2, e.getAllocatedCost());
            ps.setDate(3, e.getCreatedDate() != null ? Date.valueOf(e.getCreatedDate()) : null);
            ps.setInt(4, e.getBudgetId());
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Fund> findAll() throws SQLException {
        List<Fund> list = new ArrayList<>();
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM FUND")) {
            while (rs.next()) {
                list.add(new Fund(rs.getInt("FUND_ID"), rs.getDouble("ALLOCATED_COST"),
                        rs.getDate("CREATED_DATE") != null ? rs.getDate("CREATED_DATE").toLocalDate() : null, rs.getInt("PARENT_BUDGET_ID")));
            }
        }
        return list;
    }

    @Override
    public Fund findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM FUND WHERE FUND_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Fund(rs.getInt("FUND_ID"), rs.getDouble("ALLOCATED_COST"),
                            rs.getDate("CREATED_DATE") != null ? rs.getDate("CREATED_DATE").toLocalDate() : null, rs.getInt("PARENT_BUDGET_ID"));
                }
            }
        }
        return null;
    }
}