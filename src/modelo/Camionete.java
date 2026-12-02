package modelo;

import java.math.BigDecimal;

public class Camionete extends Veiculo {
    private static final BigDecimal PRECO_BASE_POR_HORA = new BigDecimal("200");

    public Camionete(String placa, String marca, String modelo, int anoFabricacao) {
        super(placa, marca, modelo, anoFabricacao, PRECO_BASE_POR_HORA);
    }

    @Override
    public String getTipo() {
        return "Camionete";
    }
}
