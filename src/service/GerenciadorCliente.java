package service;

import interfaces.Repositorio;
import modelo.Cliente;
import util.Validador;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorCliente implements Repositorio<Cliente> {
    private final List<Cliente> clientes = new ArrayList<>();
    private int proximoId = 1;

    @Override
    public void adicionar(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inexistente.");
        }
        if (buscarPorCpf(cliente.getCpf()) != null) {
            throw new IllegalArgumentException("Já existe um cliente com esse CPF.");
        }
        if (buscarPorCnh(cliente.getCnh()) != null) {
            throw new IllegalArgumentException("Já existe um cliente com essa CNH.");
        }
        cliente.setId(proximoId++);
        clientes.add(cliente);
    }

    @Override
    public void remover(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inexistente.");
        }
        if (!clientes.remove(cliente)) {
            throw new IllegalArgumentException("Cliente não cadastrado.");
        }
    }

    public Cliente buscarPorCpf(String cpf) {
        if (cpf == null) {
            return null;
        }
        String cpfLimpo = Validador.limparCpf(cpf);
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpfLimpo)) {
                return cliente;
            }
        }
        return null;
    }

    public Cliente buscarPorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public Cliente buscarPorCnh(String cnh) {
        if (cnh == null) {
            return null;
        }
        for (Cliente cliente : clientes) {
            if (cliente.getCnh().equals(cnh.strip())) {
                return cliente;
            }
        }
        return null;
    }

    @Override
    public List<Cliente> listar() {
        return List.copyOf(clientes);
    }
}
