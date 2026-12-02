package interfaces;

import java.math.BigDecimal;

public interface Alugavel {
    BigDecimal getPrecoBase();

    int getAnoFabricacao();

    boolean isDisponivel();

    void setDisponivel(boolean disponivel);
}
