package rs.ac.uns.ftn.db.jdbc.marketing.dao.impl;

import rs.ac.uns.ftn.db.jdbc.marketing.connection.ConnectionUtil_HikariCP;
import rs.ac.uns.ftn.db.jdbc.marketing.dao.ActivityDAO;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Activity;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActivityDAOImpl implements ActivityDAO {

    @Override
    public boolean save(Activity e) throws SQLException {
        String sql = "INSERT INTO ACTIVITY (ACTIVITY_ID, STATUS, APPROVAL_DATE, CREATED_DATE, ACTIVITY_TYPE, RELATED_PARTNER_ID) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConnectionUtil_HikariCP.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getActivityId());
            ps.setString(2, e.getStatus());

            if (e.getApprovalDate() != null) ps.setDate(3, Date.valueOf(e.getApprovalDate()));
            else ps.setNull(3, Types.DATE);

            if (e.getCreatedDate() != null) ps.setDate(4, Date.valueOf(e.getCreatedDate()));
            else ps.setNull(4, Types.DATE);

            ps.setString(5, e.getActivityType());
            ps.setInt(6, e.getPartnerId());

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Activity> findAll() throws SQLException {
        String sql = "SELECT * FROM ACTIVITY";
        List<Activity> list = new ArrayList<>();
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Activity(rs.getInt("ACTIVITY_ID"), rs.getString("STATUS"),
                        rs.getDate("APPROVAL_DATE") != null ? rs.getDate("APPROVAL_DATE").toLocalDate() : null,
                        rs.getDate("CREATED_DATE") != null ? rs.getDate("CREATED_DATE").toLocalDate() : null,
                        rs.getString("ACTIVITY_TYPE"), rs.getInt("RELATED_PARTNER_ID")));
            }
        }
        return list;
    }

    @Override
    public Activity findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM ACTIVITY WHERE ACTIVITY_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Activity(rs.getInt("ACTIVITY_ID"), rs.getString("STATUS"),
                            rs.getDate("APPROVAL_DATE") != null ? rs.getDate("APPROVAL_DATE").toLocalDate() : null,
                            rs.getDate("CREATED_DATE") != null ? rs.getDate("CREATED_DATE").toLocalDate() : null,
                            rs.getString("ACTIVITY_TYPE"), rs.getInt("RELATED_PARTNER_ID"));
                }
            }
        }
        return null;
    }

    @Override
    public boolean update(Activity e) throws SQLException {
        String sql = "UPDATE ACTIVITY SET STATUS = ?, APPROVAL_DATE = ?, ACTIVITY_TYPE = ? WHERE ACTIVITY_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getStatus());

            if (e.getApprovalDate() != null) ps.setDate(2, Date.valueOf(e.getApprovalDate()));
            else ps.setNull(2, Types.DATE);

            ps.setString(3, e.getActivityType());
            ps.setInt(4, e.getActivityId());

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean deleteById(Integer id) throws SQLException {
        String sql = "DELETE FROM ACTIVITY WHERE ACTIVITY_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}