package rs.ac.uns.ftn.db.jdbc.marketing.dao;

import rs.ac.uns.ftn.db.jdbc.marketing.model.Budget;

import java.sql.SQLException;
import java.util.List;

public interface BudgetDAO {

    boolean save(Budget e) throws SQLException;

    List<Budget> findAll() throws SQLException;

    Budget findById(Integer id) throws SQLException;
}
