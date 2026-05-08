/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpr.sistemapedidos.view.components;

import br.edu.ifpr.sistemapedidos.model.entity.Produto;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author efbaro
 */
public class ProdutoTableModel extends AbstractTableModel {

    private final String[] colunas = { "ID", "Nome", "Preco", "Categoria" };
    private List<Produto> produtos;

    public ProdutoTableModel() {
        this.produtos = new ArrayList<>();
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
        fireTableDataChanged(); // Notifica a tabela que o conteudo mudou
    }

    public void addProduto(Produto produto) {
        produtos.add(produto);
        int linha = produtos.size() - 1;
        fireTableRowsInserted(linha, linha); // notifica inserção de uma linha
    }

    public void removeProduto(int indiceLinha) {
        produtos.remove(indiceLinha);
        fireTableRowsDeleted(indiceLinha, indiceLinha);
    }

    public Produto getProdutoAt(int indiceLinha) {
        return produtos.get(indiceLinha);
    }

    @Override
    public int getRowCount() {
        return produtos.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Produto p = produtos.get(linha);
        switch (coluna) {
            case 0:
                return p.getId();
            case 1:
                return p.getNome();
            case 2:
                return String.format("R$ %.2f", p.getPreco());
            case 3:
                return p.getCategoria().getNome();
            default:
                return null;
        }
    }

    @Override
    public Class<?> getColumnClass(int coluna) {
        switch (coluna) {
            case 0:
                return Long.class;
            case 1:
                return String.class;
            case 2:
                return String.class;
            case 3:
                return String.class;
            default:
                return Object.class;
        }
    }

}
