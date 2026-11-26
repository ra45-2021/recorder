package rs.ac.uns.ftn.db.jdbc.marketing.dao;

import rs.ac.uns.ftn.db.jdbc.marketing.model.Activity;

import java.sql.SQLException;
import java.util.List;

public interface ActivityDAO {

    boolean save(Activity e) throws SQLException;

    List<Activity> findAll() throws SQLException;

    Activity findById(Integer id) throws SQLException;

    boolean update(Activity e) throws SQLException;

    boolean deleteById(Integer id) throws SQLException;
}
