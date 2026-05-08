// package br.edu.ifpr.sistemapedidos.model.dao;

// import java.util.ArrayList;
// import java.util.List;

// import br.edu.ifpr.sistemapedidos.model.entity.Cliente;

// public class ClienteDAOImpl implements ClienteDAO {
// private Long contadorId = 1L;
// private List<Cliente> clientes = new ArrayList<>();

// @Override
// public void excluir(Long id) {
// clientes.removeIf(p -> p.getId().equals(id));
// imprimeDados();
// }

// @Override
// public List<Cliente> listarTodos() {
// return clientes;
// }

// @Override
// public Cliente salvar(Cliente cliente) {
// if (cliente.getId() == null) {
// cliente.setId(contadorId++);
// clientes.add(cliente);
// } else {
// int index = clientes.indexOf(cliente);
// if (index != -1) {
// clientes.set(index, cliente);
// }
// }
// imprimeDados();
// return cliente;
// }

// private void imprimeDados() {
// System.out.println("#########");
// for (Cliente cliente : clientes) {
// System.out.println(cliente);
// }
// }
// }
