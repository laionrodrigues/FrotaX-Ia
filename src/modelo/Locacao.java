package modelo;

import java.math.BigDecimal;

public class Locacao {
    private static final int HORAS_MINIMAS = 6;
    private Cliente cliente;
    private Veiculo veiculo;
    private final int horasAlugadas;
    private final BigDecimal valorTotal;
    private boolean ativo;
    private int idVeiculoAlugado;

    public Locacao(Cliente cliente, Veiculo veiculo, int horasAlugadas, BigDecimal valorTotal) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido.");
        }
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inválido.");
        }
        if (horasAlugadas < HORAS_MINIMAS) {
            throw new IllegalArgumentException("Horas inválidas, deve ser maior que 5 horas.");
        }
        if (valorTotal == null) {
            throw new IllegalArgumentException("Valor total inválido.");
        }
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.horasAlugadas = horasAlugadas;
        this.valorTotal = valorTotal;
        this.ativo = true;
        this.idVeiculoAlugado = veiculo.getId();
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

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public boolean isAtiva() {
        return ativo;
    }

    public void encerrar() {
        this.ativo = false;
    }
    
    public int getIdVeiculoAlugado() {
        return idVeiculoAlugado;
    }
    
}
