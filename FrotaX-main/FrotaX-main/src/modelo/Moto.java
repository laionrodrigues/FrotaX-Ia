package modelo;

import java.math.BigDecimal;

public class Moto extends Veiculo {
    public Moto(String placa, String tipo, String marca, String modelo, int anoFabricacao) {
        super(placa, tipo, marca, modelo, anoFabricacao, new BigDecimal("25"));
    }
}
