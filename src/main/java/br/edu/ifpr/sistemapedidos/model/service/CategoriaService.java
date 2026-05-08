package br.edu.ifpr.sistemapedidos.model.service;

import java.sql.SQLException;
import java.util.List;

import br.edu.ifpr.sistemapedidos.model.dao.Dao;
import br.edu.ifpr.sistemapedidos.model.entity.Categoria;

public class CategoriaService {
    private Dao<Long, Categoria> categoriaDao;

    public CategoriaService(Dao<Long, Categoria> dao) {
        this.categoriaDao = dao;
    }

    public List<Categoria> listTodas() throws RuntimeException {
        try {
            return categoriaDao.list();
        } catch (SQLException e) {
            throw new RuntimeException();
        }
    }
}
