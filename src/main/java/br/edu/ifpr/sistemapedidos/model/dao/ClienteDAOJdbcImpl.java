/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.model.dao;

import br.edu.ifpr.sistemapedidos.model.entity.Cliente;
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
public class ClienteDAOJdbcImpl implements Dao<Long, Cliente> {

    @Override
    public void delete(Long id) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // 1. Abrindo um conexão com banco de dados
            conn = ConnectionFactory.getConnection();

            // 2. Preparacao do comando SQL com geracao de chave
            String sql = "DELETE from cliente WHERE id=(?)";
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
    public void create(Cliente cliente) throws SQLException {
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
            String sql = "INSERT INTO cliente (nome) VALUES (?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, cliente.getNome());

            // 3. Executar
            pstmt.executeUpdate();

            // 4. Recuperar o ID gerado pelo banco de dados
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                cliente.setId(rs.getLong(1));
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
    public Cliente retrive(Long id) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Cliente cliente = null;

        try {
            conn = ConnectionFactory.getConnection();
            String sql = "SELECT id, nome FROM cliente WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, id);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId(rs.getLong("id"));
                cliente.setNome(rs.getString("nome"));
            }
            return cliente;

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
    public void update(Cliente cliente) throws SQLException {

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 1. Abrir conexao
            conn = ConnectionFactory.getConnection();

            // 2. Preparar comando SQL (com geracao de chave
            String sql = "UPDATE cliente SET nome = ? WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, cliente.getNome());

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
    public List<Cliente> list() throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Cliente> clientes = new ArrayList<>();

        try {
            conn = ConnectionFactory.getConnection();
            String sql = "SELECT id, nome FROM cliente";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Cliente p = new Cliente();
                p.setId(rs.getLong("id"));
                p.setNome(rs.getString("nome"));
                clientes.add(p);
            }

            return clientes;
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
