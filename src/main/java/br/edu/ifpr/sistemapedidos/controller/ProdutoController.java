/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.controller;

import br.edu.ifpr.sistemapedidos.model.entity.Categoria;
import br.edu.ifpr.sistemapedidos.model.entity.Produto;
import br.edu.ifpr.sistemapedidos.model.service.CategoriaService;
import br.edu.ifpr.sistemapedidos.model.service.ProdutoService;
import br.edu.ifpr.sistemapedidos.view.components.CategoriaComboBoxModel;
import br.edu.ifpr.sistemapedidos.view.mainframe.ProdutoView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author efbaro
 */
public class ProdutoController {

    private ProdutoView view;
    private ProdutoService service;
    private CategoriaService categoriaService;

    public ProdutoController(ProdutoView view, ProdutoService service, CategoriaService categoriaService) {
        this.view = view;
        this.service = service;
        this.categoriaService = categoriaService;

        // registra o listener do botao
        this.view.getBtnSalvar().addActionListener(new SalvarListener());
        this.view.getBtnExcluir().addActionListener(new RemoverListener());
        this.view.getBtnUpdate().addActionListener(new UpdateListener());

        // Carrega categorias
        carregaCategorias();
        // Carrega os dados iniciais da tabela
        atualizarTabela();
    }

    private class RemoverListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            int linhaSelecionada = view.getTabelaProdutos().getSelectedRow();
            if (linhaSelecionada != -1) {
                Produto produto = view.getTableModel().getProdutoAt(linhaSelecionada);

                service.excluir(produto.getId());

                view.getTableModel().removeProduto(linhaSelecionada);
                atualizarTabela();

            } else {
                JOptionPane.showMessageDialog(view, "Selecione um produto");
            }

        }
    }

    private class SalvarListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent ae) {
            try {
                String nome = view.getTxtNome().getText();
                double preco = Double.parseDouble(view.getTxtPreco().getText());
                Categoria cat = (Categoria) view.getCBCategoria().getSelectedItem();

                Produto produto = new Produto(nome, preco);
                produto.setCategoria(cat);

                service.salvar(produto);
                JOptionPane.showMessageDialog(view, "Produto salvo com sucesso!");

                view.getTxtNome().setText("");
                view.getTxtPreco().setText("");
                atualizarTabela();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, "Preco invalido");
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(view, e.getMessage());
            } catch (RuntimeException e) {
                JOptionPane.showMessageDialog(view, "Erro no Banco de Dados" + e.getMessage());
            }
        }

    }

    private class UpdateListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent ae) {
            int linhaSelecionada = view.getTabelaProdutos().getSelectedRow();
            if (linhaSelecionada != -1) {
                try {
                    Long id = view.getTableModel().getProdutoAt(linhaSelecionada).getId();

                    String nome = view.getTxtNome().getText();
                    double preco = Double.parseDouble(view.getTxtPreco().getText());
                    Categoria cat = (Categoria) view.getCBCategoria().getSelectedItem();

                    Produto produto = new Produto(nome, preco);
                    produto.setId(id);
                    produto.setCategoria(cat);

                    service.atualizar(produto);
                    JOptionPane.showMessageDialog(view, "Produto atualizado com sucesso!");

                    view.getTxtNome().setText("");
                    view.getTxtPreco().setText("");
                    atualizarTabela();
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(view, "Preco invalido");
                } catch (IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(view, e.getMessage());
                } catch (RuntimeException e) {
                    JOptionPane.showMessageDialog(view, "Erro no Banco de Dados" + e.getMessage());
                }
            }
        }
    }

    private void carregaCategorias() {
        List<Categoria> categorias = new ArrayList<>();

        try {
            categorias = categoriaService.listTodas();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Erro no Banco de Dados" + e.getMessage());
        }

        ((CategoriaComboBoxModel) view.getCBCategoria().getModel()).setCategorias(categorias);
    }

    private void atualizarTabela() {
        // Preencher a JTable com a lista de produtos (simplificado)
        // Aqui você usaria um TableModel customizado. Por enquanto, apenas exibirá
        // algo.
        // Para enxugar, podemos deixar essa implementação para a próxima aula.
        // Neste momento, apenas mostramos que a tabela será atualizada

        List<Produto> produtos = new ArrayList<>();

        // Consulta todos os produtos atraves do service
        try {
            produtos = service.listarTodos();
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(view, "Erro no Banco de Dados" + e.getMessage());
        }

        // Atualiza o modelo da tabela.
        view.getTableModel().setProdutos(produtos);
    }

}
