package service;

import interfaces.Repositorio;
import modelo.Veiculo;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorVeiculo implements Repositorio<Veiculo> {
    private final List<Veiculo> veiculos = new ArrayList<>();
    private int proximoId = 1;

    @Override
    public void adicionar(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        if (buscarPorPlaca(veiculo.getPlaca()) != null) {
            throw new IllegalArgumentException("Já existe um veículo cadastrado com a placa " + veiculo.getPlaca() + ".");
        }
        veiculo.setId(proximoId++);
        veiculos.add(veiculo);
    }

    public Veiculo buscarPorPlaca(String placa) {
        if (placa == null) {
            return null;
        }
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa.strip())) {
                return v;
            }
        }
        return null;
    }
    public Veiculo buscarPorId(int id) {
        for (Veiculo v : veiculos) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    @Override
    public void remover(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        if (!veiculo.isDisponivel()) {
            throw new IllegalStateException("Não é possível remover um veículo que está alugado.");
        }
        if (!veiculos.remove(veiculo)) {
            throw new IllegalArgumentException("Veículo não cadastrado.");
        }
    }

    @Override
    public List<Veiculo> listar() {
        return List.copyOf(veiculos);
    }
}
