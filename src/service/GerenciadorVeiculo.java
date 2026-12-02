package service;

import interfaces.Repositorio;
import modelo.Veiculo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GerenciadorVeiculo implements Repositorio<Veiculo> {
    private final List<Veiculo> veiculos = new ArrayList<>();
    private int proximoId = 1;

    public void adicionarVeiculo(Veiculo veiculo) {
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
    public void removerVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        veiculos.remove(veiculo);
    }

    public List<Veiculo> listarVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }

    @Override
    public void adicionar(Veiculo veiculo) {
        adicionarVeiculo(veiculo);
    }

    @Override
    public void remover(Veiculo veiculo) {
        removerVeiculo(veiculo);
    }

    @Override
    public List<Veiculo> listar() {
        return listarVeiculos();
    }
}
