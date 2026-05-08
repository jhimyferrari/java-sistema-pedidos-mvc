/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.view.mainframe;

import br.edu.ifpr.sistemapedidos.model.entity.Categoria;
import br.edu.ifpr.sistemapedidos.view.components.CategoriaComboBoxModel;
import br.edu.ifpr.sistemapedidos.view.components.ProdutoTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Locale.Category;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 *
 * @author efbaro
 */
public class ProdutoView extends JFrame {

    private JTextField txtNome;
    private JTextField txtPreco;
    private JButton btnSalvar;
    private JButton btnExcluir;
    private JButton btnUpdate;
    private JTable tabelaProdutos;
    private ProdutoTableModel tableModel;

    private JComboBox<Categoria> cbCategoria;

    public ProdutoView() {
        setTitle("Cadastro de Produtos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        // Painel de formulário
        JPanel panelForm = new JPanel(new GridLayout(3, 2));

        panelForm.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        panelForm.add(txtNome);

        panelForm.add(new JLabel("Preço:"));
        txtPreco = new JTextField();
        panelForm.add(txtPreco);

        panelForm.add(new JLabel("Categoria"));
        cbCategoria = new JComboBox<>(new CategoriaComboBoxModel());
        panelForm.add(cbCategoria);

        add(panelForm, BorderLayout.NORTH);

        JPanel botoesPanel = new JPanel();
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");
        btnUpdate = new JButton("Atualizar");
        botoesPanel.add(btnSalvar);
        botoesPanel.add(btnExcluir);
        botoesPanel.add(btnUpdate);

        add(botoesPanel, BorderLayout.SOUTH);

        // Tabela com modelo customizado
        tableModel = new ProdutoTableModel();
        tabelaProdutos = new JTable(tableModel);
        add(new JScrollPane(tabelaProdutos), BorderLayout.CENTER);

        setVisible(true);
    }

    // Getters para os componentes (serão usados pelo controller)
    public JTextField getTxtNome() {
        return txtNome;
    }

    public JTextField getTxtPreco() {
        return txtPreco;
    }

    public JButton getBtnSalvar() {
        return btnSalvar;
    }

    public JTable getTabelaProdutos() {
        return tabelaProdutos;
    }

    public ProdutoTableModel getTableModel() {
        return tableModel;
    }

    public JComboBox<Categoria> getCBCategoria() {
        return cbCategoria;
    }

    public JButton getBtnExcluir() {
        return btnExcluir;
    }

    public JButton getBtnUpdate() {
        return btnUpdate;
    }

}
