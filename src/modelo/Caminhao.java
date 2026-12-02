package modelo;

import java.math.BigDecimal;

public class Caminhao extends Veiculo {
    public Caminhao(String placa,String tipo, String marca, String modelo, int anoFabricacao) {
        super(placa, tipo, marca, modelo, anoFabricacao, new BigDecimal("350"));
    }
}
