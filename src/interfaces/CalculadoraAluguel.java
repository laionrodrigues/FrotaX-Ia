package interfaces;

import modelo.Cliente;
import modelo.Veiculo;

import java.math.BigDecimal;

public interface CalculadoraAluguel {
    BigDecimal calcularAluguel(Veiculo veiculo, Cliente cliente, int horas);
}
