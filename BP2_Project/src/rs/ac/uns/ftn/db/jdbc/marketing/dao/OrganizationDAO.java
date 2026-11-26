package rs.ac.uns.ftn.db.jdbc.marketing.dao;

import rs.ac.uns.ftn.db.jdbc.marketing.model.Organization;

import java.sql.SQLException;
import java.util.List;

public interface OrganizationDAO {

    boolean save(Organization e) throws SQLException;

    List<Organization> findAll() throws SQLException;

    Organization findById(Integer id) throws SQLException;
}
