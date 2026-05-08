// /*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
// to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit
// this template
// */
// package br.edu.ifpr.sistemapedidos.model.dao;

// import br.edu.ifpr.sistemapedidos.model.entity.Produto;
// import java.util.ArrayList;
// import java.util.List;

// /**
// *
// * @author efbaro
// */
// public class ProdutoDAOImpl implements Dao<Long, Produto> {

// private List<Produto> produtos = new ArrayList<>();
// private Long contadorId = 1L;

// @Override
// public void create(Produto produto) {

// if (produto.getId() == null) {
// produto.setId(contadorId++);
// produtos.add(produto);
// } else {
// // atualização (simplificado)
// int index = produtos.indexOf(produto);
// if (index != -1)
// produtos.set(index, produto);
// }
// return produto;
// }

// @Override
// public List<Produto> listarTodos() {
// return produtos;
// }

// }
