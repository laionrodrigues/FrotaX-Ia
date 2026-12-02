package service;

import interfaces.CalculadoraAluguel;
import modelo.Cliente;
import modelo.Locacao;
import modelo.Veiculo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Financeiro implements CalculadoraAluguel {
    private static final int HORAS_MINIMAS = 6;

    private final GerenciadorCliente gerenciadorCliente;
    private final GerenciadorVeiculo gerenciadorVeiculo;
    private final List<Locacao> locacoes = new ArrayList<>();
    private BigDecimal precoFinal;

    public Financeiro(GerenciadorVeiculo gerenciadorVeiculo, GerenciadorCliente gerenciadorCliente) {
        this.gerenciadorVeiculo = gerenciadorVeiculo;
        this.gerenciadorCliente = gerenciadorCliente;
    }
    
    public BigDecimal calcularAluguelPorDados(int idVeiculo, String placa, int idCliente, String cpf, int horas) {
        Veiculo veiculo = buscarVeiculoPorIdEPlaca(idVeiculo, placa);
        Cliente cliente = buscarClientePorIdECpf(idCliente, cpf);
        return calcularAluguel(veiculo, cliente, horas);
    }

    @Override
    public BigDecimal calcularAluguel(Veiculo veiculo, Cliente cliente, int horas) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inexistente.");
        }
        if (horas < HORAS_MINIMAS) {
            throw new IllegalArgumentException("Horas inválidas, deve ser maior que 5 horas.");
        }
        
        int anoAtual = Year.now().getValue();
        int anoFabricacao = veiculo.getAnoFabricacao();

        BigDecimal horasBig = BigDecimal.valueOf(horas);
        BigDecimal precoBase = veiculo.getPrecoBase();

        int anosDeUso = Math.max(0, anoAtual - anoFabricacao);

        if (anosDeUso == 0) {
            precoFinal = precoBase.multiply(horasBig).setScale(2, RoundingMode.HALF_EVEN);
        } else {
            BigDecimal percentualAnosDeUso = BigDecimal.valueOf(anosDeUso)
                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_EVEN);
            BigDecimal desconto = precoBase.multiply(percentualAnosDeUso);
            BigDecimal valorComDesconto = precoBase.subtract(desconto);
            precoFinal = valorComDesconto.multiply(horasBig).setScale(2, RoundingMode.HALF_EVEN);
        }
        return precoFinal;
    }

    public Locacao alugar(int idVeiculo, String placa, int idCliente, String cpf, int horas) {
        Veiculo veiculo = buscarVeiculoPorIdEPlaca(idVeiculo, placa);
        Cliente cliente = buscarClientePorIdECpf(idCliente, cpf);

        if (!veiculo.isDisponivel()) {
            throw new IllegalStateException("Este veículo já está alugado.");
        }
        if (buscarLocacaoAtivaPorCliente(cliente) != null) {
            throw new IllegalStateException("Este cliente já possui um aluguel ativo.");
        }

        BigDecimal valorTotal = calcularAluguel(veiculo, cliente, horas);
        veiculo.setDisponivel(false);

        Locacao locacao = new Locacao(cliente, veiculo, horas, valorTotal);
        locacoes.add(locacao);
        return locacao;
    }

    public Locacao desalugarPorCliente(int idCliente, String cpf) {
        Cliente cliente = buscarClientePorIdECpf(idCliente, cpf);
        Locacao locacao = buscarLocacaoAtivaPorCliente(cliente);

        if (locacao == null) {
            throw new IllegalStateException("Este cliente não possui aluguel ativo.");
        }

        locacao.encerrar();
        locacao.getVeiculo().setDisponivel(true);
        return locacao;
    }

    public Locacao buscarLocacaoAtivaPorCliente(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        for (Locacao locacao : locacoes) {
            if (locacao.isAtiva() && locacao.getCliente().equals(cliente)) {
                return locacao;
            }
        }
        return null;
    }

    public List<Locacao> listarLocacoes() {
        return List.copyOf(locacoes);
    }

    private Veiculo buscarVeiculoPorIdEPlaca(int id, String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("Informe a placa do veículo.");
        }
        String placaLimpa = placa.strip().toUpperCase();

        for (Veiculo v : gerenciadorVeiculo.listarVeiculos()) {
            if (v.getId() == id && v.getPlaca().equalsIgnoreCase(placaLimpa)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Veículo não encontrado com ID " + id + " e placa " + placaLimpa + ".");
    }

    private Cliente buscarClientePorIdECpf(int id, String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("Informe o CPF do cliente.");
        }
        String cpfLimpo = cpf.replace(".", "").replace("-", "").strip();

        for (Cliente c : gerenciadorCliente.listarClientes()) {
            if (c.getId() == id && c.getCpf().equals(cpfLimpo)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Cliente não encontrado com ID " + id + " e CPF informado.");
    }

    public BigDecimal getPrecoFinal() {
        return precoFinal;
    }
}