package br.edu.ifpr.sistemapedidos.view.components;

import java.util.List;

import javax.swing.DefaultComboBoxModel;

import br.edu.ifpr.sistemapedidos.model.entity.Categoria;

public class CategoriaComboBoxModel extends DefaultComboBoxModel {

    public void setCategorias(List<Categoria> categorias) {
        removeAllElements();
        for (Categoria categoria : categorias) {
            addElement(categoria);
        }
    }
}
