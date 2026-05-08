package br.edu.ifpr.sistemapedidos.view.components;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import br.edu.ifpr.sistemapedidos.model.entity.Cliente;

public class ClienteTableModel extends AbstractTableModel {
    private final String[] colunas = { "ID", "Nome" };
    private List<Cliente> clientes;

    public ClienteTableModel() {
        this.clientes = new ArrayList<>();
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
        fireTableDataChanged();
    }

    public void addCliente(Cliente cliente) {
        this.clientes.add(cliente);
        int linha = this.clientes.size();
        fireTableRowsInserted(linha, linha);
    }

    public Cliente getClienteAt(int linha) {
        return this.clientes.get(linha);
    }

    public void removeCliente(int linha) {
        this.clientes.remove(linha);
        fireTableRowsDeleted(linha, linha);
    }

    @Override
    public String getColumnName(int coluna) {
        return this.colunas[coluna];
    }

    @Override
    public int getColumnCount() {
        return this.colunas.length;
    }

    @Override
    public int getRowCount() {
        return this.clientes.size();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Cliente c = this.clientes.get(rowIndex);
        switch (columnIndex) {
            case 0:

                return c.getId();
            case 1:
                return c.getNome();
            default:
                return null;
        }
    }
}
