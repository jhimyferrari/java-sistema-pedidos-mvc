package br.edu.ifpr.sistemapedidos.main;

import br.edu.ifpr.sistemapedidos.model.dao.CategoriaDAOJdbcImpl;
import br.edu.ifpr.sistemapedidos.model.dao.Dao;
import br.edu.ifpr.sistemapedidos.model.dao.ProdutoDAOJdbcImpl;
import br.edu.ifpr.sistemapedidos.model.entity.Categoria;
import br.edu.ifpr.sistemapedidos.model.entity.Produto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TesteCategoriaProduto {
    public static void main(String[] args) throws SQLException {
        try {
            CategoriaDAOJdbcImpl categoriaDAO = new CategoriaDAOJdbcImpl();
            ProdutoDAOJdbcImpl produtoDAO = new ProdutoDAOJdbcImpl();

            Categoria categoria = new Categoria();
            categoria.setNome("Casacos");
            categoriaDAO.create(categoria);

            categoria.setNome("Celular");
            categoriaDAO.create(categoria);

            categoria.setNome("Comida");
            categoriaDAO.create(categoria);

            List<Categoria> categorias = categoriaDAO.list();

            System.out.println("Lista de categorias:");
            for (Categoria c : categorias) {
                System.out.println("ID: " + c.getId() + " | Nome: " + c.getNome());
            }

            if (categorias.isEmpty()) {
                System.out.println("Nenhum categoria encontrada");
                return;
            }

            Categoria categoriaEscolhida = categorias.get(0);

            Produto novoProduto = new Produto();
            novoProduto.setNome("Sobretudo");
            novoProduto.setPreco(120.5);
            novoProduto.setCategoria(categoriaEscolhida);
            produtoDAO.create(novoProduto);
            System.out.println("Produto cadastrado com sucesso");
            System.out.println("ID Gerado: " + novoProduto.getId());

            novoProduto.setNome("Motorola");
            novoProduto.setPreco(1200.00);
            categoriaEscolhida = categorias.get(1);
            novoProduto.setCategoria(categoriaEscolhida);
            produtoDAO.create(novoProduto);
            System.out.println("Produto cadastrado com sucesso");
            System.out.println("ID Gerado: " + novoProduto.getId());

            novoProduto.setNome("Hambuer");
            novoProduto.setPreco(20.00);
            categoriaEscolhida = categorias.get(2);
            novoProduto.setCategoria(categoriaEscolhida);
            produtoDAO.create(novoProduto);
            System.out.println("Produto cadastrado com sucesso");
            System.out.println("ID Gerado: " + novoProduto.getId());

            List<Produto> produtos = produtoDAO.list();

            System.out.println("\n=== LISTA DE PRODUTOS ===");
            for (Produto p : produtos) {
                System.out.println(
                        "ID: " + p.getId() +
                                " | Nome: " + p.getNome() +
                                " | Preço: R$ " + p.getPreco() +
                                " | Categoria: " + p.getCategoria().getNome());

            }

        } catch (Exception e) {
            System.out.println("Erro ao executar o teste!" + e.getMessage());
        }
    }
}
