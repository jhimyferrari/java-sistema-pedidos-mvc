/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.model.dao;

import br.edu.ifpr.sistemapedidos.model.entity.Categoria;
import br.edu.ifpr.sistemapedidos.model.entity.Produto;
import br.edu.ifpr.sistemapedidos.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author efbaro
 */
public class ProdutoDAOJdbcImpl implements Dao<Long, Produto> {

    @Override
    public void create(Produto produto) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        /**
         * O try não possue catch porque o método declara throws SQLException na
         * sua assinatura. Isso significa que qualquer exceção do tipo SQLException
         * (ou suas subclasses) que ocorra dentro do try é propagada para o método
         * chamador (a camada Service), em vez de ser tratada localmente.
         */
        try {
            // 1. Abrir conexao
            conn = ConnectionFactory.getConnection();

            // 2. Preparar comando SQL (com geracao de chave
            String sql = "INSERT INTO produto (nome, preco,categoria_id) VALUES (?, ?,?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, produto.getNome());
            pstmt.setDouble(2, produto.getPreco());
            pstmt.setLong(3, produto.getCategoria().getId());

            // 3. Executar
            pstmt.executeUpdate();

            // 4. Recuperar o ID gerado pelo banco de dados
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                produto.setId(rs.getLong(1));
            }

            /**
             * Se uma execao for gerada neste bloco, primerio o finally e executado,
             * depois a execao sera propagada, Portanto, as conexoes sempre
             * serao fechadas.
             */
        } finally {
            // 5. Fechar recursos na ordem inversa da abertura
            // ResultSet -> PreparedStatement -> Connection
            if (rs != null) {
                // Try interno para nao propagar a exececao e nao
                // fechar os demais recursos
                try {
                    rs.close();
                } catch (SQLException e) {
                    // Mandar para um arquivo de log por exemplo
                }
            }

            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    // log
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                    // log
                }
            }
        }
    }

    @Override
    public Produto retrive(Long id) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Produto produto = null;
        Categoria categoria = null;

        try {
            conn = ConnectionFactory.getConnection();
            String sql = "SELECT p.id, p.nome, p.preco, c.id c.nome FROM produto p INNER JOIN categoria c WHERE p.id = ? AND p.categoria_id = c.id";
            pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, id);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                categoria = new Categoria();
                categoria.setId(rs.getLong("c.id"));
                categoria.setNome(rs.getString("c.nome"));
                produto = new Produto();
                produto.setId(rs.getLong("p.id"));
                produto.setNome(rs.getString("p.nome"));
                produto.setPreco(rs.getDouble("p.preco"));

                produto.setCategoria(categoria);
            }
            return produto;

        } finally {
            // 5. Fechar recursos na ordem inversa da abertura
            // ResultSet -> PreparedStatement -> Connection
            if (rs != null) {
                // Try interno para nao propagar a exececao e nao
                // fechar os demais recursos
                try {
                    rs.close();
                } catch (SQLException e) {
                    // Mandar para um arquivo de log por exemplo
                }
            }

            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    // log
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                    // log
                }
            }
        }
    }

    @Override
    public void update(Produto produto) throws SQLException {

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 1. Abrir conexao
            conn = ConnectionFactory.getConnection();

            // 2. Preparar comando SQL (com geracao de chave
            String sql = "UPDATE produto SET nome = ?, preco = ?, categoria_id =? WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, produto.getNome());
            pstmt.setDouble(2, produto.getPreco());
            pstmt.setLong(3, produto.getCategoria().getId());
            pstmt.setLong(4, produto.getId());

            // 3. Executar
            pstmt.executeUpdate();

        } finally {
            // 5. Fechar recursos na ordem inversa da abertura
            // PreparedStatement -> Connection

            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    // log
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                    // log
                }
            }
        }
    }

    @Override
    public void delete(Long id) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 1. Abrir conexao
            conn = ConnectionFactory.getConnection();

            // 2. Preparar comando SQL (com geracao de chave
            String sql = "DELETE FROM produto WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, id);

            // 3. Executar
            pstmt.executeUpdate();

        } finally {
            // 5. Fechar recursos na ordem inversa da abertura
            // PreparedStatement -> Connection
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    // log
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                    // log
                }
            }
        }
    }

    @Override
    public List<Produto> list() throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Produto> produtos = new ArrayList<>();

        try {
            conn = ConnectionFactory.getConnection();
            String sql = "SELECT p.id, p.nome, p.preco, c.id, c.nome FROM produto p INNER JOIN categoria c WHERE p.categoria_id = c.id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Produto p = new Produto();
                Categoria c = new Categoria();
                c.setId(rs.getLong("c.id"));
                c.setNome(rs.getString("c.nome"));
                p.setId(rs.getLong("p.id"));
                p.setNome(rs.getString("p.nome"));
                p.setPreco(rs.getDouble("p.preco"));

                p.setCategoria(c);
                produtos.add(p);
            }

            return produtos;
        } finally {
            // 5. Fechar recursos na ordem inversa da abertura
            // ResultSet -> PreparedStatement -> Connection
            if (rs != null) {
                // Try interno para nao propagar a exececao e nao
                // fechar os demais recursos
                try {
                    rs.close();
                } catch (SQLException e) {
                    // Mandar para um arquivo de log por exemplo
                }
            }

            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    // log
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                    // log
                }
            }
        }
    }
}
