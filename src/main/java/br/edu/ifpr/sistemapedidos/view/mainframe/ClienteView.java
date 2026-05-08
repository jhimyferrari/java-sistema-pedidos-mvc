package br.edu.ifpr.sistemapedidos.view.mainframe;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.HeadlessException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import br.edu.ifpr.sistemapedidos.view.components.ClienteTableModel;

public class ClienteView extends JFrame {
    private JTextField tfNome;
    private JButton btnSalvar;
    private JButton btnRemover;
    private JTable tblClientes;
    private ClienteTableModel tableModel;

    public ClienteView() throws HeadlessException {
        setTitle("Cadastro de Clientes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridLayout(2, 2));
        panelForm.add(new JLabel("Nome:"));
        tfNome = new JTextField();
        panelForm.add(tfNome);

        add(panelForm, BorderLayout.NORTH);

        JPanel panelButtons = new JPanel();
        btnSalvar = new JButton("Salvar");
        btnRemover = new JButton("Remover");
        panelButtons.add(btnSalvar);
        panelButtons.add(btnRemover);

        add(panelButtons, BorderLayout.SOUTH);

        tableModel = new ClienteTableModel();
        tblClientes = new JTable(tableModel);
        add(new JScrollPane(tblClientes), BorderLayout.CENTER);

        setVisible(true);
    }

    public JTextField getTfNome() {
        return tfNome;
    }

    public void setTfNome(JTextField tfNome) {
        this.tfNome = tfNome;
    }

    public JButton getBtnSalvar() {
        return btnSalvar;
    }

    public JButton getBtnRemover() {
        return btnRemover;
    }

    public void setBtnSalvar(JButton btnSalvar) {
        this.btnSalvar = btnSalvar;
    }

    public JTable getTblClientes() {
        return tblClientes;
    }

    public void setTblClientes(JTable tblClientes) {
        this.tblClientes = tblClientes;
    }

    public ClienteTableModel getTableModel() {
        return tableModel;
    }
}
