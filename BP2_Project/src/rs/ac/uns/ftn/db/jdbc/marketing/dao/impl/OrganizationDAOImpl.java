package rs.ac.uns.ftn.db.jdbc.marketing.dao.impl;

import rs.ac.uns.ftn.db.jdbc.marketing.connection.ConnectionUtil_HikariCP;
import rs.ac.uns.ftn.db.jdbc.marketing.dao.OrganizationDAO;
import rs.ac.uns.ftn.db.jdbc.marketing.model.Organization;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrganizationDAOImpl implements OrganizationDAO {
    @Override
    public boolean save(Organization e) throws SQLException {
        String sql = "INSERT INTO ORGANIZATION (ORG_ID, REGION, MARKET, COUNTRY) VALUES (?, ?, ?, ?)";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getOrgId());
            ps.setString(2, e.getRegion());
            ps.setString(3, e.getMarket());
            ps.setString(4, e.getCountry());
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Organization> findAll() throws SQLException {
        List<Organization> list = new ArrayList<>();
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM ORGANIZATION")) {
            while (rs.next()) {
                list.add(new Organization(rs.getInt("ORG_ID"), rs.getString("REGION"), rs.getString("MARKET"), rs.getString("COUNTRY")));
            }
        }
        return list;
    }

    @Override
    public Organization findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM ORGANIZATION WHERE ORG_ID = ?";
        try (Connection con = ConnectionUtil_HikariCP.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Organization(rs.getInt("ORG_ID"), rs.getString("REGION"), rs.getString("MARKET"), rs.getString("COUNTRY"));
                }
            }
        }
        return null;
    }
}