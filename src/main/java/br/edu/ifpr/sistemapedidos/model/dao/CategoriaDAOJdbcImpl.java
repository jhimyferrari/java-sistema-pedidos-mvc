/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.model.dao;

import br.edu.ifpr.sistemapedidos.model.entity.Categoria;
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
 * @author Aluno
 */
public class CategoriaDAOJdbcImpl implements Dao<Long, Categoria> {

    @Override
    public void delete(Long id) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // 1. Abrindo um conexão com banco de dados
            conn = ConnectionFactory.getConnection();

            // 2. Preparacao do comando SQL com geracao de chave
            String sql = "DELETE from categoria WHERE id=(?)";
            pstmt = conn.prepareStatement(sql,
                    Statement.RETURN_GENERATED_KEYS);
            pstmt.setLong(1, id);

            // 3. Executar
            pstmt.executeUpdate();

        } finally {
            // 5. Fechar recursos na ordem inversa da abertura
            // ResultSet -> PreparedStatement -> Connection
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    // Mandar para um arquivo de log
                }
            }

            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    // Arquivo de log
                }
            }

            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    // Arquivo de log
                }
            }
        }

    }

    @Override
    public void create(Categoria categoria) throws SQLException {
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
            String sql = "INSERT INTO categoria (nome) VALUES (?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, categoria.getNome());

            // 3. Executar
            pstmt.executeUpdate();

            // 4. Recuperar o ID gerado pelo banco de dados
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                categoria.setId(rs.getLong(1));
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
    public Categoria retrive(Long id) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Categoria categoria = null;

        try {
            conn = ConnectionFactory.getConnection();
            String sql = "SELECT id, nome FROM categoria WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, id);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                categoria = new Categoria();
                categoria.setId(rs.getLong("id"));
                categoria.setNome(rs.getString("nome"));
            }
            return categoria;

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
    public void update(Categoria categoria) throws SQLException {

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 1. Abrir conexao
            conn = ConnectionFactory.getConnection();

            // 2. Preparar comando SQL (com geracao de chave
            String sql = "UPDATE categoria SET nome = ? WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, categoria.getNome());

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
    public List<Categoria> list() throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Categoria> categorias = new ArrayList<>();

        try {
            conn = ConnectionFactory.getConnection();
            String sql = "SELECT id, nome FROM categoria";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Categoria p = new Categoria();
                p.setId(rs.getLong("id"));
                p.setNome(rs.getString("nome"));
                categorias.add(p);
            }

            return categorias;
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
