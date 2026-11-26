package rs.ac.uns.ftn.db.jdbc.marketing.dao;

import rs.ac.uns.ftn.db.jdbc.marketing.model.Fund;

import java.sql.SQLException;
import java.util.List;

public interface FundDAO {

    boolean save(Fund e) throws SQLException;

    List<Fund> findAll() throws SQLException;

    Fund findById(Integer id) throws SQLException;
}
