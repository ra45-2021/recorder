package rs.ac.uns.ftn.db.jdbc.marketing.dao;

import rs.ac.uns.ftn.db.jdbc.marketing.model.Partner;

import java.sql.SQLException;
import java.util.List;

public interface PartnerDAO {

    boolean save(Partner e) throws SQLException;

    List<Partner> findAll() throws SQLException;

    Partner findById(Integer id) throws SQLException;

    boolean update(Partner e) throws SQLException;

    boolean deleteById(Integer id) throws SQLException;
}
