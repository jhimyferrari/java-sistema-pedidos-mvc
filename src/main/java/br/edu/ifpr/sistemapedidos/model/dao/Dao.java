package br.edu.ifpr.sistemapedidos.model.dao;

import java.sql.SQLException;
import java.util.List;

public interface Dao<PK, T> {

    public void create(T entity) throws SQLException;

    public T retrive(PK id) throws SQLException;

    public void update(T entity) throws SQLException;

    public void delete(PK id) throws SQLException;

    public List<T> list() throws SQLException;
}
