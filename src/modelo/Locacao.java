package modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Locacao {
    public static final int HORAS_MINIMAS = 6;

    private final Cliente cliente;
    private final Veiculo veiculo;
    private final int horasAlugadas;
    private final BigDecimal valorTotal;
    private final LocalDateTime inicio;
    private LocalDateTime devolucao;
    private BigDecimal multa = BigDecimal.ZERO.setScale(2);
    private boolean ativo;

    public Locacao(Cliente cliente, Veiculo veiculo, int horasAlugadas, BigDecimal valorTotal, LocalDateTime inicio) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido.");
        }
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inválido.");
        }
        if (horasAlugadas < HORAS_MINIMAS) {
            throw new IllegalArgumentException("Horas inválidas: o aluguel mínimo é de " + HORAS_MINIMAS + " horas.");
        }
        if (valorTotal == null || valorTotal.signum() <= 0) {
            throw new IllegalArgumentException("Valor total inválido.");
        }
        if (inicio == null) {
            throw new IllegalArgumentException("Data de início inválida.");
        }
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.horasAlugadas = horasAlugadas;
        this.valorTotal = valorTotal;
        this.inicio = inicio;
        this.ativo = true;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public int getHorasAlugadas() {
        return horasAlugadas;
    }

    /** Valor do aluguel contratado, sem multa. */
    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getPrevisaoDevolucao() {
        return inicio.plusHours(horasAlugadas);
    }

    /** Momento da devolução, ou null enquanto a locação está ativa. */
    public LocalDateTime getDevolucao() {
        return devolucao;
    }

    public BigDecimal getMulta() {
        return multa;
    }

    /** Valor do aluguel somado à multa por atraso. */
    public BigDecimal getValorFinal() {
        return valorTotal.add(multa);
    }

    public boolean isAtiva() {
        return ativo;
    }

    public void encerrar(LocalDateTime devolucao, BigDecimal multa) {
        if (!ativo) {
            throw new IllegalStateException("Esta locação já foi encerrada.");
        }
        if (devolucao == null || devolucao.isBefore(inicio)) {
            throw new IllegalArgumentException("Data de devolução inválida.");
        }
        if (multa == null || multa.signum() < 0) {
            throw new IllegalArgumentException("Multa inválida.");
        }
        this.devolucao = devolucao;
        this.multa = multa;
        this.ativo = false;
    }
}
