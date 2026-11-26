package rs.ac.uns.ftn.db.jdbc.marketing.dao.impl;

import rs.ac.uns.ftn.db.jdbc.marketing.connection.ConnectionUtil_HikariCP;
import rs.ac.uns.ftn.db.jdbc.marketing.dao.PartnerDAO;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Partner;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PartnerDAOImpl implements PartnerDAO {
    @Override
    public boolean save(Partner e) throws SQLException {
        String sql = "INSERT INTO PARTNER (PARTNER_ID, COMPANY_NAME, PARTNER_TYPE, RELATED_PARTNER_ID) VALUES (?, ?, ?, ?)";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getPartnerId());
            ps.setString(2, e.getCompanyName());
            ps.setString(3, e.getPartnerType());
            ps.setInt(4, e.getParentPartnerId());
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Partner> findAll() throws SQLException {
        List<Partner> list = new ArrayList<>();
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM PARTNER")) {
            while (rs.next()) {
                list.add(new Partner(rs.getInt("PARTNER_ID"), rs.getString("COMPANY_NAME"), rs.getString("PARTNER_TYPE"), rs.getInt("RELATED_PARTNER_ID")));
            }
        }
        return list;
    }

    @Override
    public Partner findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM PARTNER WHERE PARTNER_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Partner(rs.getInt("PARTNER_ID"), rs.getString("COMPANY_NAME"), rs.getString("PARTNER_TYPE"), rs.getInt("RELATED_PARTNER_ID"));
                }
            }
        }
        return null;
    }

    @Override
    public boolean update(Partner e) throws SQLException {
        String sql = "UPDATE PARTNER SET COMPANY_NAME = ?, PARTNER_TYPE = ? WHERE PARTNER_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getCompanyName());
            ps.setString(2, e.getPartnerType());
            ps.setInt(3, e.getPartnerId());
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean deleteById(Integer id) throws SQLException {
        String sql = "DELETE FROM PARTNER WHERE PARTNER_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}