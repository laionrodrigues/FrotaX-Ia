package modelo;

import java.math.BigDecimal;

public class Moto extends Veiculo {
    private static final BigDecimal PRECO_BASE_POR_HORA = new BigDecimal("25");

    public Moto(String placa, String marca, String modelo, int anoFabricacao) {
        super(placa, marca, modelo, anoFabricacao, PRECO_BASE_POR_HORA);
    }

    @Override
    public String getTipo() {
        return "Moto";
    }
}
