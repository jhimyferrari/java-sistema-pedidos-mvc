package br.edu.ifpr.sistemapedidos.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.edu.ifpr.sistemapedidos.model.entity.Cliente;
import br.edu.ifpr.sistemapedidos.model.service.ClienteService;
import br.edu.ifpr.sistemapedidos.view.mainframe.ClienteView;

public class ClienteController {
    private ClienteView view;
    private ClienteService service;

    public ClienteController(ClienteView view, ClienteService service) {
        this.view = view;
        this.service = service;

        this.view.getBtnSalvar().addActionListener(new SalvaListener());
        this.view.getBtnRemover().addActionListener(new RemoverListener());

        atualizarTabela();
    }

    private class SalvaListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            try {

                String nome = view.getTfNome().getText();

                Cliente cliente = new Cliente(nome);

                service.salvar(cliente);
                limpaTela();

                view.getTableModel().addCliente(cliente);
                atualizarTabela();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(view, ex.getMessage());
            }
        }

        public void limpaTela() {
            view.getTfNome().setText("");
        }
    }

    private class RemoverListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            int linhaSelecionada = view.getTblClientes().getSelectedRow();
            if (linhaSelecionada != -1) {
                Cliente cliente = view.getTableModel().getClienteAt(linhaSelecionada);

                service.excluir(cliente.getId());

                view.getTableModel().removeCliente(linhaSelecionada);
                atualizarTabela();

            } else {
                JOptionPane.showMessageDialog(view, "Selecione um cliente");
            }

        }
    }

    private void atualizarTabela() {
        // Consultar todos os produtos através do service
        List<Cliente> clientes = new ArrayList<>();

        // Consulta todos os produtos atraves do service
        try {
            clientes = service.listarTodos();
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(view, "Erro no Banco de Dados" + e.getMessage());
        }

        // Atualiza o modelo da tabela.
        view.getTableModel().setClientes(clientes);
    }

}
