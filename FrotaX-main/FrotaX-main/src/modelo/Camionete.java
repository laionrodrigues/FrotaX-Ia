package modelo;

import java.math.BigDecimal;

public class Camionete extends Veiculo {
    public Camionete(String placa, String tipo, String marca, String modelo, int anoFabricacao) {
        super(placa, tipo, marca, modelo, anoFabricacao, new BigDecimal("200"));
    }
}