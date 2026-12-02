package util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Set;

public class VerificarString {

    private VerificarString() {}

    private static final Set<String> PARTICULAS_DE_NOME = Set.of("de", "da", "do", "das", "dos", "e");
    private static final int TAMANHO_MAXIMO_SIGLA = 3;

    /** Nome de pessoa: "  maria DA silva " vira "Maria da Silva". */
    public static String formatarNomeProprio(String texto) {
        return formatarPalavras(texto, false);
    }

    /** Marca/modelo/tipo: "land rover" vira "Land Rover"; siglas (BMW, GTI) e códigos (HB20) são preservados. */
    public static String formatarNomeVeiculo(String texto) {
        return formatarPalavras(texto, true);
    }

    private static String formatarPalavras(String texto, boolean veiculo) {
        if (texto == null) {
            return null;
        }
        String[] palavras = texto.strip().split("\s+");
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < palavras.length; i++) {
            if (palavras[i].isEmpty()) {
                continue;
            }
            if (resultado.length() > 0) {
                resultado.append(' ');
            }
            resultado.append(formatarPalavra(palavras[i], i == 0, veiculo));
        }
        return resultado.toString();
    }

    private static String formatarPalavra(String palavra, boolean primeira, boolean veiculo) {
        String minuscula = palavra.toLowerCase();
        if (!veiculo && !primeira && PARTICULAS_DE_NOME.contains(minuscula)) {
            return minuscula;
        }
        if (veiculo) {
            boolean temDigito = palavra.chars().anyMatch(Character::isDigit);
            boolean sigla = palavra.length() <= TAMANHO_MAXIMO_SIGLA && palavra.equals(palavra.toUpperCase());
            if (temDigito || sigla) {
                return palavra.toUpperCase();
            }
        }
        // Primeira letra de cada parte (separadas por hífen) em maiúscula, o resto em minúscula.
        StringBuilder formatada = new StringBuilder();
        boolean inicioDeParte = true;
        for (char c : minuscula.toCharArray()) {
            formatada.append(inicioDeParte ? Character.toUpperCase(c) : c);
            inicioDeParte = (c == '-');
        }
        return formatada.toString();
    }

    public static String formatarTodasLetrasMaiusculas(String texto) {
        if (texto == null || texto.isEmpty()) {
            return texto;
        }
        return texto.strip().toUpperCase();
    }
    
    public static String formatarMoedaReal(BigDecimal preco) {
        if (preco == null) {
            return "R$ 0,00";
        }

        Locale brasil = Locale.of("pt", "BR");
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(brasil);

        return formatoMoeda.format(preco);
    }

    /** Aceita o formato antigo (AAA1234) e o Mercosul (AAA1A23), ignorando espaços e caixa. */
    public static boolean validarPlaca(String texto) {
        return texto != null && texto.strip().toUpperCase().matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}");
    }
}
