/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.main;

import br.edu.ifpr.sistemapedidos.controller.ClienteController;
import br.edu.ifpr.sistemapedidos.controller.ProdutoController;
import br.edu.ifpr.sistemapedidos.model.dao.CategoriaDAOJdbcImpl;
import br.edu.ifpr.sistemapedidos.model.dao.ClienteDAOJdbcImpl;
import br.edu.ifpr.sistemapedidos.model.dao.Dao;
import br.edu.ifpr.sistemapedidos.model.dao.ProdutoDAOJdbcImpl;
import br.edu.ifpr.sistemapedidos.model.entity.Categoria;
import br.edu.ifpr.sistemapedidos.model.entity.Cliente;
import br.edu.ifpr.sistemapedidos.model.entity.Produto;
import br.edu.ifpr.sistemapedidos.model.service.CategoriaService;
import br.edu.ifpr.sistemapedidos.model.service.ClienteService;
import br.edu.ifpr.sistemapedidos.model.service.ProdutoService;
import br.edu.ifpr.sistemapedidos.view.mainframe.ClienteView;
import br.edu.ifpr.sistemapedidos.view.mainframe.ProdutoView;

/**
 *
 * @author efbaro
 */
public class Main {
    public static void main(String[] args) {

        Dao<Long, Categoria> daoCat = new CategoriaDAOJdbcImpl();// new ProdutoDAOImpl();
        CategoriaService categoriaService = new CategoriaService(daoCat);

        Dao<Long, Produto> daoProd = new ProdutoDAOJdbcImpl();// new ProdutoDAOImpl();
        ProdutoService service = new ProdutoService(daoProd);
        ProdutoView view = new ProdutoView();
        new ProdutoController(view, service, categoriaService);

        Dao<Long, Cliente> daoCli = new ClienteDAOJdbcImpl();
        ClienteService serviceCli = new ClienteService(daoCli);
        ClienteView viewCli = new ClienteView();
        new ClienteController(viewCli, serviceCli);
        /*
         * // Configurar a interface grafica no EDT (Event Dispatch Thread)
         * // Explicar depois para os alunos.
         * SwingUtilities.invokeLater(() -> {
         * ProdutoDAO dao = new ProdutoDAOImpl();
         * ProdutoService service = new ProdutoService(dao);
         * ProdutoView view = new ProdutoView();
         * new ProdutoController(view, service);
         * });
         */
    }
}
