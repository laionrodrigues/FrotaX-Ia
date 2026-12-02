package service;

import interfaces.CalculadoraAluguel;
import modelo.Cliente;
import modelo.Locacao;
import modelo.Veiculo;
import util.Validador;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Financeiro implements CalculadoraAluguel {
    /** Atraso de até 15 minutos na devolução não gera multa. */
    private static final Duration TOLERANCIA_ATRASO = Duration.ofMinutes(15);
    /** Cada hora iniciada de atraso custa o preço/hora acrescido de 50%. */
    private static final BigDecimal FATOR_MULTA = new BigDecimal("1.5");
    private final GerenciadorCliente gerenciadorCliente;
    private final GerenciadorVeiculo gerenciadorVeiculo;
    private final List<Locacao> locacoes = new ArrayList<>();
    private final Clock relogio;

    public Financeiro(GerenciadorVeiculo gerenciadorVeiculo, GerenciadorCliente gerenciadorCliente) {
        this(gerenciadorVeiculo, gerenciadorCliente, Clock.systemDefaultZone());
    }

    /** O relógio é injetado para os prazos e multas poderem ser testados sem esperar. */
    public Financeiro(GerenciadorVeiculo gerenciadorVeiculo, GerenciadorCliente gerenciadorCliente, Clock relogio) {
        this.gerenciadorVeiculo = gerenciadorVeiculo;
        this.gerenciadorCliente = gerenciadorCliente;
        this.relogio = relogio;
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
        if (horas < Locacao.HORAS_MINIMAS) {
            throw new IllegalArgumentException("Horas inválidas: o aluguel mínimo é de " + Locacao.HORAS_MINIMAS + " horas.");
        }
        
        return calcularPrecoPorHora(veiculo).multiply(BigDecimal.valueOf(horas)).setScale(2, RoundingMode.HALF_EVEN);
    }

    /** Preço base do veículo já com o desconto de 1% por ano de uso. */
    private BigDecimal calcularPrecoPorHora(Veiculo veiculo) {
        int anosDeUso = Math.max(0, Year.now().getValue() - veiculo.getAnoFabricacao());
        BigDecimal percentualAnosDeUso = BigDecimal.valueOf(anosDeUso)
                .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_EVEN);
        BigDecimal precoBase = veiculo.getPrecoBase();
        return precoBase.subtract(precoBase.multiply(percentualAnosDeUso));
    }

    public Locacao alugar(int idVeiculo, String placa, int idCliente, String cpf, int horas, BigDecimal saldoCliente) {
        if (saldoCliente == null) {
            throw new IllegalArgumentException("Informe o saldo do cliente.");
        }
        Veiculo veiculo = buscarVeiculoPorIdEPlaca(idVeiculo, placa);
        Cliente cliente = buscarClientePorIdECpf(idCliente, cpf);

        if (!veiculo.isDisponivel()) {
            throw new IllegalStateException("Este veículo já está alugado.");
        }
        if (buscarLocacaoAtivaPorCliente(cliente) != null) {
            throw new IllegalStateException("Este cliente já possui um aluguel ativo.");
        }

        BigDecimal valorTotal = calcularAluguel(veiculo, cliente, horas);
        if (saldoCliente.compareTo(valorTotal) < 0) {
            throw new IllegalStateException("Saldo insuficiente para o aluguel.");
        }

        Locacao locacao = new Locacao(cliente, veiculo, horas, valorTotal, LocalDateTime.now(relogio));
        veiculo.setDisponivel(false);
        locacoes.add(locacao);
        return locacao;
    }

    public Locacao desalugarPorCliente(int idCliente, String cpf) {
        Cliente cliente = buscarClientePorIdECpf(idCliente, cpf);
        Locacao locacao = buscarLocacaoAtivaPorCliente(cliente);

        if (locacao == null) {
            throw new IllegalStateException("Este cliente não possui aluguel ativo.");
        }

        LocalDateTime agora = LocalDateTime.now(relogio);
        locacao.encerrar(agora, calcularMulta(locacao, agora));
        locacao.getVeiculo().setDisponivel(true);
        return locacao;
    }

    private BigDecimal calcularMulta(Locacao locacao, LocalDateTime devolucao) {
        Duration atraso = Duration.between(locacao.getPrevisaoDevolucao(), devolucao);
        if (atraso.compareTo(TOLERANCIA_ATRASO) <= 0) {
            return BigDecimal.ZERO.setScale(2);
        }
        long horasIniciadas = (atraso.toMinutes() + 59) / 60;
        return calcularPrecoPorHora(locacao.getVeiculo())
                .multiply(FATOR_MULTA)
                .multiply(BigDecimal.valueOf(horasIniciadas))
                .setScale(2, RoundingMode.HALF_EVEN);
    }

    /** Remove o cliente do cadastro, desde que ele não tenha um aluguel ativo. */
    public void removerCliente(Cliente cliente) {
        if (buscarLocacaoAtivaPorCliente(cliente) != null) {
            throw new IllegalStateException("Não é possível remover um cliente com aluguel ativo. Faça a devolução antes.");
        }
        gerenciadorCliente.remover(cliente);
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

        Veiculo veiculo = gerenciadorVeiculo.buscarPorId(id);
        if (veiculo == null || !veiculo.getPlaca().equals(placaLimpa)) {
            throw new IllegalArgumentException("Veículo não encontrado com ID " + id + " e placa " + placaLimpa + ".");
        }
        return veiculo;
    }

    private Cliente buscarClientePorIdECpf(int id, String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("Informe o CPF do cliente.");
        }
        String cpfLimpo = Validador.limparCpf(cpf);

        Cliente cliente = gerenciadorCliente.buscarPorId(id);
        if (cliente == null || !cliente.getCpf().equals(cpfLimpo)) {
            throw new IllegalArgumentException("Cliente não encontrado com ID " + id + " e CPF informado.");
        }
        return cliente;
    }
}