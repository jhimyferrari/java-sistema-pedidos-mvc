/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.model.service;

import br.edu.ifpr.sistemapedidos.model.dao.Dao;
import br.edu.ifpr.sistemapedidos.model.entity.Produto;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author efbaro
 */
public class ProdutoService {

    private Dao<Long, Produto> dao;

    public ProdutoService(Dao<Long, Produto> dao) {
        this.dao = dao;
    }

    public void excluir(Long id) {
        try {
            dao.delete(id);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir produto do banco de dados", e);

        }
    }

    public void atualizar(Produto produto) {
        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto e obrigatorio");
        }
        if (produto.getPreco() <= 0) {
            throw new IllegalArgumentException("Preco deve ser positivo");
        }
        if (produto.getCategoria() == null) {
            throw new IllegalArgumentException("Categoria é obrigatória");
        }
        try {
            dao.update(produto);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar" + "produto no banco de dados", e);
        }
    }

    public void salvar(Produto produto) throws IllegalArgumentException,
            RuntimeException {
        // Exemplo de validaçao simples
        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto e obrigatorio");
        }
        if (produto.getPreco() <= 0) {
            throw new IllegalArgumentException("Preco deve ser positivo");
        }
        if (produto.getCategoria() == null) {
            throw new IllegalArgumentException("Categoria é obrigatória");
        }
        try {
            dao.create(produto);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar "
                    + "produto no banco de dados", e);
        }
    }

    public List<Produto> listarTodos() {
        try {
            return dao.list();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar "
                    + "produtos no banco de dados", e);
        }

    }
}
