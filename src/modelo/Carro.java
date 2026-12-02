package modelo;

import java.math.BigDecimal;

public class Carro extends Veiculo {
    public Carro(String placa,String tipo, String marca, String modelo, int anoFabricacao) {
        super(placa, tipo, marca, modelo, anoFabricacao, new BigDecimal("50"));
    }
}
