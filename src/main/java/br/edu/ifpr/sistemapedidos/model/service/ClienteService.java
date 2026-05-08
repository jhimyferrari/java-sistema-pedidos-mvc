package br.edu.ifpr.sistemapedidos.model.service;

import java.sql.SQLException;
import java.util.List;

import br.edu.ifpr.sistemapedidos.model.dao.Dao;
import br.edu.ifpr.sistemapedidos.model.entity.Cliente;

public class ClienteService {
    private Dao<Long, Cliente> dao;

    public ClienteService(Dao<Long, Cliente> dao) {
        this.dao = dao;
    }

    public void excluir(Long id) {
        try {
            dao.delete(id);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir cliente do banco de dados", e);

        }
    }

    public void salvar(Cliente cliente) throws IllegalArgumentException,
            RuntimeException {
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do cliente é obrigatório");
        }
        try {
            dao.create(cliente);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar "
                    + "cliente no banco de dados", e);
        }
    }

    public List<Cliente> listarTodos() {
        try {
            return dao.list();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar clientes no banco de dados", e);
        }
    }

}
