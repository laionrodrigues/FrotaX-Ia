package modelo;

import interfaces.Alugavel;
import util.VerificarString;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.Normalizer;
import java.time.Year;

public abstract class Veiculo implements Alugavel {
    private int id;
    private String placa;
    private String marca;
    private String modelo;
    private int anoFabricacao;  
    private BigDecimal precoBase;
    private boolean disponivel;

    public Veiculo(String placa, String marca, String modelo, int anoFabricacao, BigDecimal precoBase){
        setPlaca(placa);
        setMarca(marca);
        setModelo(modelo);
        setAnoFabricacao(anoFabricacao);
        setPrecoBase(precoBase);
        setDisponivel(true);
    }

    public String toString() {
        return  "ID: " + getId() + "\nTIPO: " + getTipo();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("O campo placa não pode estar vazio.");
        }
        if (!VerificarString.validarPlaca(placa)) {
            throw new IllegalArgumentException("Placa inválida. Use o formato AAA1234 ou AAA1A23 (Mercosul).");
        }
        placa = VerificarString.formatarTodasLetrasMaiusculas(placa);
        this.placa = placa;
    }

    /** Tipo do veículo, definido pela própria classe (Carro, Moto, Camionete, Caminhão). */
    public abstract String getTipo();

    /** Cria o veículo da classe correspondente ao tipo informado (aceita "caminhao" ou "caminhão"). */
    public static Veiculo criar(String tipo, String placa, String marca, String modelo, int anoFabricacao) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("O campo tipo não pode estar vazio.");
        }
        String tipoNormalizado = Normalizer.normalize(tipo.strip(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase();
        return switch (tipoNormalizado) {
            case "carro" -> new Carro(placa, marca, modelo, anoFabricacao);
            case "moto" -> new Moto(placa, marca, modelo, anoFabricacao);
            case "camionete" -> new Camionete(placa, marca, modelo, anoFabricacao);
            case "caminhao" -> new Caminhao(placa, marca, modelo, anoFabricacao);
            default -> throw new IllegalArgumentException(
                    "Tipo de veículo inválido.\nApenas carro, moto, camionete ou caminhão.");
        };
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("O campo modelo não pode estar vazio.");
        }
        modelo = VerificarString.formatarNomeVeiculo(modelo);
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("O campo marca não pode estar vazio.");
        }
        marca = VerificarString.formatarNomeVeiculo(marca);
        this.marca = marca;
    }

    public BigDecimal getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(BigDecimal precoBase) {
        if (precoBase == null) {
            throw new IllegalArgumentException("O campo preço base não pode estar vazio.");
        }
        if (precoBase.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço base deve ser maior que 0.");
        }
        this.precoBase = precoBase.setScale(2, RoundingMode.HALF_EVEN);
    }

    public void setAnoFabricacao(int anoFabricacao) {
        int anoMinimo = Year.now().plusYears(-6).getValue();
        int anoMaximo = Year.now().plusYears(1).getValue();

        if (anoFabricacao < anoMinimo || anoFabricacao > anoMaximo) {
            throw new IllegalArgumentException("Ano inválido. O ano deve ser entre " + anoMinimo + " e " + anoMaximo + ".");
        }

        this.anoFabricacao = anoFabricacao;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
