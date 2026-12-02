package teste;

import modelo.*;
import service.Financeiro;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;

import util.VerificarString;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.ZoneId;
import java.time.ZoneOffset;

/**
 * Testes automatizados simples (sem dependências externas).
 * Para rodar: compile o projeto e execute a classe teste.Testes
 * (com a pasta src no classpath, para as imagens serem encontradas).
 * Sai com código 1 se algum teste falhar.
 */
public class Testes {
    private static final String CPF_ANA = "04903206009";
    private static final String CPF_BIA = "11144477735";
    private static final String CNH_ANA = "67821509566";
    private static final String CNH_BIA = "12345678026";

    private static int passaram = 0;
    private static int falharam = 0;

    // ---------- mini framework ----------

    private interface Caso {
        void executar() throws Exception;
    }

    private static void teste(String nome, Caso caso) {
        try {
            caso.executar();
            passaram++;
            System.out.println("  ok     " + nome);
        } catch (Throwable e) {
            falharam++;
            System.out.println("  FALHOU " + nome + " -> " + e);
        }
    }

    private static void igual(Object esperado, Object atual) {
        if (!java.util.Objects.equals(esperado, atual)) {
            throw new AssertionError("esperado [" + esperado + "] mas veio [" + atual + "]");
        }
    }

    private static void verdadeiro(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }

    private static void lanca(Class<? extends Throwable> tipo, Caso caso) {
        try {
            caso.executar();
        } catch (Throwable e) {
            if (tipo.isInstance(e)) {
                return;
            }
            throw new AssertionError("esperava " + tipo.getSimpleName() + " mas veio " + e);
        }
        throw new AssertionError("esperava " + tipo.getSimpleName() + " mas nada foi lançado");
    }

    // ---------- cenário ----------

    private static int anoAtual() {
        return Year.now().getValue();
    }

    private static Cliente ana() {
        return new Cliente("Ana", "Lima", LocalDate.of(1990, 1, 1), CPF_ANA, CNH_ANA);
    }

    /** Relógio controlável para testar prazos e multas sem esperar. */
    private static class RelogioFalso extends Clock {
        private Instant agora = Instant.parse("2026-01-10T10:00:00Z");

        void avancar(Duration tempo) {
            agora = agora.plus(tempo);
        }

        @Override
        public ZoneId getZone() {
            return ZoneOffset.UTC;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return agora;
        }
    }

    /** Repositórios + serviço de locação, já com 1 carro (id 1), 1 caminhão (id 2) e a cliente Ana (id 1). */
    private static class Cenario {
        final GerenciadorVeiculo veiculos = new GerenciadorVeiculo();
        final GerenciadorCliente clientes = new GerenciadorCliente();
        final RelogioFalso relogio = new RelogioFalso();
        final Financeiro financeiro = new Financeiro(veiculos, clientes, relogio);
        final Veiculo carro = new Carro("ABC1D23", "Toyota", "Corolla", anoAtual() - 3);
        final Veiculo caminhao = new Caminhao("CAM1A11", "Volvo", "FH", anoAtual());
        final Cliente ana = ana();

        Cenario() {
            veiculos.adicionar(carro);
            veiculos.adicionar(caminhao);
            clientes.adicionar(ana);
        }
    }

    // ---------- testes ----------

    public static void main(String[] args) {
        System.out.println("== Item 1: preço/saldo sem estado compartilhado ==");
        testesItem1();

        System.out.println();
        System.out.println("== Item 2: remoção com aluguel ativo ==");
        testesItem2();

        System.out.println();
        System.out.println("== Item 3: formatação de textos ==");
        testesItem3();

        System.out.println();
        System.out.println("== Item 4: recursos das telas ==");
        testesItem4();

        System.out.println();
        System.out.println("== Item 5: tipo do veículo vem da classe ==");
        testesItem5();

        System.out.println();
        System.out.println("== Item 6: placa, espaços e CNH única ==");
        testesItem6();

        System.out.println();
        System.out.println("== Melhoria 7: horas mínimas e data de nascimento ==");
        testesMelhoria7();

        System.out.println();
        System.out.println("== Melhoria 8: busca por ID ==");
        testesMelhoria8();

        System.out.println();
        System.out.println("== Melhoria 9: datas da locação e multa por atraso ==");
        testesMelhoria9();

        System.out.println();
        System.out.println("== Melhoria 10: API única dos repositórios ==");
        testesMelhoria10();

        System.out.println();
        System.out.println(passaram + " testes passaram, " + falharam + " falharam.");
        System.exit(falharam == 0 ? 0 : 1);
    }

    private static void testesItem1() {
        teste("saldo é comparado com o preço do aluguel pedido, não com um cálculo anterior", () -> {
            Cenario c = new Cenario();
            // cálculo anterior barato (carro 6h) não pode "contaminar" o aluguel do caminhão
            c.financeiro.calcularAluguel(c.carro, c.ana, 6);
            lanca(IllegalStateException.class,
                    () -> c.financeiro.alugar(2, "CAM1A11", 1, CPF_ANA, 100, new BigDecimal("300")));
            verdadeiro(c.caminhao.isDisponivel(), "veículo não pode ficar indisponível após falha");
        });

        teste("aluga quando o saldo cobre o valor", () -> {
            Cenario c = new Cenario();
            Locacao l = c.financeiro.alugar(1, "ABC1D23", 1, CPF_ANA, 10, new BigDecimal("485.00"));
            igual(new BigDecimal("485.00"), l.getValorTotal());
            verdadeiro(!c.carro.isDisponivel(), "veículo deve ficar indisponível");
        });
    }

    private static void testesItem2() {
        teste("não remove cliente com aluguel ativo", () -> {
            Cenario c = new Cenario();
            c.financeiro.alugar(1, "ABC1D23", 1, CPF_ANA, 10, new BigDecimal("1000"));
            lanca(IllegalStateException.class, () -> c.financeiro.removerCliente(c.ana));
            igual(1, c.clientes.listar().size());
        });

        teste("remove cliente depois da devolução", () -> {
            Cenario c = new Cenario();
            c.financeiro.alugar(1, "ABC1D23", 1, CPF_ANA, 10, new BigDecimal("1000"));
            c.financeiro.desalugarPorCliente(1, CPF_ANA);
            c.financeiro.removerCliente(c.ana);
            igual(0, c.clientes.listar().size());
        });

        teste("não remove veículo alugado", () -> {
            Cenario c = new Cenario();
            c.financeiro.alugar(1, "ABC1D23", 1, CPF_ANA, 10, new BigDecimal("1000"));
            lanca(IllegalStateException.class, () -> c.veiculos.remover(c.carro));
            igual(2, c.veiculos.listar().size());
        });

        teste("remove veículo disponível", () -> {
            Cenario c = new Cenario();
            c.veiculos.remover(c.caminhao);
            igual(1, c.veiculos.listar().size());
        });

        teste("remover item que não está cadastrado é erro", () -> {
            Cenario c = new Cenario();
            c.veiculos.remover(c.caminhao);
            lanca(IllegalArgumentException.class, () -> c.veiculos.remover(c.caminhao));
            c.financeiro.removerCliente(c.ana);
            lanca(IllegalArgumentException.class, () -> c.financeiro.removerCliente(c.ana));
        });
    }

    private static void testesItem3() {
        teste("nome: remove espaços sobrando e coloca cada palavra em maiúscula inicial", () -> {
            igual("Ana Maria", VerificarString.formatarNomeProprio("  ana   maria "));
            igual("João", VerificarString.formatarNomeProprio("JOÃO"));
            igual("Maria-Clara", VerificarString.formatarNomeProprio("maria-clara"));
        });

        teste("nome: partículas ficam em minúsculas", () -> {
            igual("Maria da Silva", VerificarString.formatarNomeProprio("MARIA DA SILVA"));
            igual("De Souza", VerificarString.formatarNomeProprio("de souza"));
            igual("Souza dos Santos", VerificarString.formatarNomeProprio("souza dos santos"));
        });

        teste("veículo: espaço no início não duplica letras", () -> {
            igual("Toyota", VerificarString.formatarNomeVeiculo(" toyota"));
        });

        teste("veículo: preserva siglas e códigos com número", () -> {
            igual("BMW", VerificarString.formatarNomeVeiculo("BMW"));
            igual("HB20", VerificarString.formatarNomeVeiculo("hb20"));
            igual("Gol GTI", VerificarString.formatarNomeVeiculo("gol GTI"));
        });

        teste("veículo: nomes compostos mantêm maiúsculas de cada parte", () -> {
            igual("Land Rover", VerificarString.formatarNomeVeiculo("land rover"));
            igual("Mercedes-Benz", VerificarString.formatarNomeVeiculo("mercedes-benz"));
            igual("Classe E", VerificarString.formatarNomeVeiculo("classe E"));
        });

        teste("formatadores aceitam null e vazio", () -> {
            igual(null, VerificarString.formatarNomeProprio(null));
            igual("", VerificarString.formatarNomeVeiculo("   "));
        });

        teste("cliente e veículo usam os formatadores", () -> {
            Cliente cl = new Cliente(" maria ", "de souza", LocalDate.of(1990, 1, 1), CPF_ANA, CNH_ANA);
            igual("Maria De Souza", cl.getNomeCompleto());
            Veiculo v = new Carro("ABC1D23", " land rover", "range ROVER", anoAtual());
            igual("Land Rover", v.getMarca());
            igual("Range Rover", v.getModelo());
        });
    }

    private static void testesItem4() {
        teste("telas e .form não usam caminhos absolutos do disco", () -> {
            java.nio.file.Path pasta = java.nio.file.Path.of("src", "visao");
            try (var arquivos = java.nio.file.Files.list(pasta)) {
                for (java.nio.file.Path arquivo : arquivos.toList()) {
                    String nome = arquivo.getFileName().toString();
                    if (!nome.endsWith(".java") && !nome.endsWith(".form")) {
                        continue;
                    }
                    String conteudo = java.nio.file.Files.readString(arquivo);
                    // procura "C:\Users" no .form e "C:\\Users" (barra escapada) no .java
                    verdadeiro(!conteudo.contains("C:\\Users") && !conteudo.contains("C:\\\\Users"),
                            nome + " referencia um arquivo fora do projeto");
                }
            }
        });

        teste("imagens usadas pelas telas existem no classpath", () -> {
            for (String recurso : new String[]{"/imagens/Logo.png", "/imagens/TelaLoguin.png", "/imagens/TelaCoringa.png"}) {
                verdadeiro(Testes.class.getResource(recurso) != null, "recurso não encontrado: " + recurso);
            }
        });
    }

    private static void testesItem5() {
        teste("cada classe informa o próprio tipo", () -> {
            igual("Carro", new Carro("ABC1D23", "Toyota", "Corolla", anoAtual()).getTipo());
            igual("Moto", new Moto("MOT1A11", "Honda", "CG", anoAtual()).getTipo());
            igual("Camionete", new Camionete("CAM2B22", "Toyota", "Hilux", anoAtual()).getTipo());
            igual("Caminhão", new Caminhao("CAM1A11", "Volvo", "FH", anoAtual()).getTipo());
        });

        teste("fábrica cria a classe certa, com o preço base do tipo", () -> {
            Veiculo moto = Veiculo.criar("moto", "MOT1A11", "Honda", "CG", anoAtual());
            verdadeiro(moto instanceof Moto, "esperava Moto, veio " + moto.getClass().getSimpleName());
            igual(new BigDecimal("25.00"), moto.getPrecoBase());

            Veiculo carro = Veiculo.criar("CARRO", "ABC1D23", "Toyota", "Corolla", anoAtual());
            verdadeiro(carro instanceof Carro, "esperava Carro");
            igual(new BigDecimal("50.00"), carro.getPrecoBase());

            Veiculo camionete = Veiculo.criar("Camionete", "CAM2B22", "Toyota", "Hilux", anoAtual());
            verdadeiro(camionete instanceof Camionete, "esperava Camionete");
            igual(new BigDecimal("200.00"), camionete.getPrecoBase());
        });

        teste("fábrica aceita caminhão com ou sem acento", () -> {
            Veiculo a = Veiculo.criar(" Caminhao ", "CAM1A11", "Volvo", "FH", anoAtual());
            Veiculo b = Veiculo.criar("CAMINHÃO", "CAM1A12", "Volvo", "FH", anoAtual());
            verdadeiro(a instanceof Caminhao && b instanceof Caminhao, "esperava Caminhao nos dois casos");
            igual("Caminhão", a.getTipo());
            igual(new BigDecimal("350.00"), b.getPrecoBase());
        });

        teste("fábrica rejeita tipo desconhecido ou vazio", () -> {
            lanca(IllegalArgumentException.class, () -> Veiculo.criar("bicicleta", "ABC1D23", "X", "Y", anoAtual()));
            lanca(IllegalArgumentException.class, () -> Veiculo.criar("", "ABC1D23", "X", "Y", anoAtual()));
            lanca(IllegalArgumentException.class, () -> Veiculo.criar(null, "ABC1D23", "X", "Y", anoAtual()));
        });
    }

    private static void testesItem6() {
        teste("placa aceita formato antigo (AAA1234) e Mercosul (AAA1A23)", () -> {
            igual("ABC1234", new Carro("ABC1234", "X", "Y", anoAtual()).getPlaca());
            igual("ABC1D23", new Carro("ABC1D23", "X", "Y", anoAtual()).getPlaca());
        });

        teste("placa ignora espaços e maiúsculas/minúsculas", () -> {
            igual("ABC1D23", new Carro("  abc1d23 ", "X", "Y", anoAtual()).getPlaca());
        });

        teste("placa rejeita formatos que não existem", () -> {
            for (String invalida : new String[]{"1234567", "ABCDEFG", "ABC12345", "AB1234", "ABC-123", "AB1C234"}) {
                lanca(IllegalArgumentException.class, () -> new Carro(invalida, "X", "Y", anoAtual()));
            }
            verdadeiro(!VerificarString.validarPlaca(null), "null não é placa válida");
        });

        teste("CPF aceita espaços e pontuação e é guardado só com dígitos", () -> {
            Cliente c = new Cliente("Ana", "Lima", LocalDate.of(1990, 1, 1), " 049.032.060-09 ", CNH_ANA);
            igual(CPF_ANA, c.getCpf());
        });

        teste("CNH aceita espaços nas pontas", () -> {
            Cliente c = new Cliente("Ana", "Lima", LocalDate.of(1990, 1, 1), CPF_ANA, " " + CNH_ANA + " ");
            igual(CNH_ANA, c.getCnh());
        });

        teste("busca de cliente por CPF ignora espaços e pontuação", () -> {
            Cenario c = new Cenario();
            igual(c.ana, c.clientes.buscarPorCpf(" 049.032.060-09 "));
        });

        teste("não cadastra dois clientes com a mesma CNH", () -> {
            Cenario c = new Cenario();
            Cliente outra = new Cliente("Bia", "Souza", LocalDate.of(1992, 3, 4), CPF_BIA, CNH_ANA);
            lanca(IllegalArgumentException.class, () -> c.clientes.adicionar(outra));
        });

        teste("cadastra clientes com CPF e CNH diferentes", () -> {
            Cenario c = new Cenario();
            c.clientes.adicionar(new Cliente("Bia", "Souza", LocalDate.of(1992, 3, 4), CPF_BIA, CNH_BIA));
            igual(2, c.clientes.listar().size());
        });
    }

    private static void testesMelhoria7() {
        teste("menos de 6 horas é recusado com mensagem clara (cálculo e locação)", () -> {
            Cenario c = new Cenario();
            try {
                c.financeiro.calcularAluguel(c.carro, c.ana, 5);
                throw new AssertionError("deveria recusar 5 horas");
            } catch (IllegalArgumentException e) {
                verdadeiro(e.getMessage().contains("6 horas"), "mensagem: " + e.getMessage());
            }
            try {
                new Locacao(c.ana, c.carro, 5, BigDecimal.TEN, LocalDateTime.now());
                throw new AssertionError("deveria recusar 5 horas");
            } catch (IllegalArgumentException e) {
                verdadeiro(e.getMessage().contains("6 horas"), "mensagem: " + e.getMessage());
            }
        });

        teste("exatamente 6 horas é aceito", () -> {
            Cenario c = new Cenario();
            igual(new BigDecimal("291.00"), c.financeiro.calcularAluguel(c.carro, c.ana, 6));
        });

        teste("data de nascimento no futuro ou muito antiga é recusada", () -> {
            lanca(IllegalArgumentException.class,
                    () -> new Cliente("Ana", "Lima", LocalDate.now().plusDays(1), CPF_ANA, CNH_ANA));
            lanca(IllegalArgumentException.class,
                    () -> new Cliente("Ana", "Lima", LocalDate.of(1800, 1, 1), CPF_ANA, CNH_ANA));
        });

        teste("idade mínima de 21 anos: no dia do aniversário pode, um dia antes não", () -> {
            LocalDate hoje = LocalDate.now();
            new Cliente("Ana", "Lima", hoje.minusYears(21), CPF_ANA, CNH_ANA);
            lanca(IllegalArgumentException.class,
                    () -> new Cliente("Ana", "Lima", hoje.minusYears(21).plusDays(1), CPF_ANA, CNH_ANA));
        });
    }

    private static void testesMelhoria8() {
        teste("repositórios encontram por ID e devolvem null quando não existe", () -> {
            Cenario c = new Cenario();
            igual(c.carro, c.veiculos.buscarPorId(1));
            igual(c.caminhao, c.veiculos.buscarPorId(2));
            igual(null, c.veiculos.buscarPorId(99));
            igual(c.ana, c.clientes.buscarPorId(1));
            igual(null, c.clientes.buscarPorId(99));
        });

        teste("aluguel exige que ID e placa/CPF pertençam ao mesmo cadastro", () -> {
            Cenario c = new Cenario();
            // ID do carro (1) com a placa do caminhão
            lanca(IllegalArgumentException.class,
                    () -> c.financeiro.alugar(1, "CAM1A11", 1, CPF_ANA, 10, new BigDecimal("1000")));
            // ID de cliente inexistente
            lanca(IllegalArgumentException.class,
                    () -> c.financeiro.alugar(1, "ABC1D23", 7, CPF_ANA, 10, new BigDecimal("1000")));
            // CPF formatado e placa em minúsculas são aceitos
            c.financeiro.alugar(1, " abc1d23 ", 1, "049.032.060-09", 10, new BigDecimal("1000"));
        });
    }

    /** Aluga o carro (3 anos de uso: R$ 48,50/h) por 10h e devolve a locação criada. */
    private static Locacao alugarCarro10h(Cenario c) {
        return c.financeiro.alugar(1, "ABC1D23", 1, CPF_ANA, 10, new BigDecimal("1000"));
    }

    private static void testesMelhoria9() {
        teste("locação registra início e previsão de devolução", () -> {
            Cenario c = new Cenario();
            Locacao l = alugarCarro10h(c);
            igual(LocalDateTime.of(2026, 1, 10, 10, 0), l.getInicio());
            igual(LocalDateTime.of(2026, 1, 10, 20, 0), l.getPrevisaoDevolucao());
            igual(null, l.getDevolucao());
        });

        teste("devolução no prazo não tem multa e registra a data", () -> {
            Cenario c = new Cenario();
            alugarCarro10h(c);
            c.relogio.avancar(Duration.ofHours(9));
            Locacao l = c.financeiro.desalugarPorCliente(1, CPF_ANA);
            igual(new BigDecimal("0.00"), l.getMulta());
            igual(new BigDecimal("485.00"), l.getValorFinal());
            igual(LocalDateTime.of(2026, 1, 10, 19, 0), l.getDevolucao());
            verdadeiro(!l.isAtiva(), "locação deve ficar encerrada");
        });

        teste("atraso dentro da tolerância de 15 minutos não gera multa", () -> {
            Cenario c = new Cenario();
            alugarCarro10h(c);
            c.relogio.avancar(Duration.ofHours(10).plusMinutes(15));
            igual(new BigDecimal("0.00"), c.financeiro.desalugarPorCliente(1, CPF_ANA).getMulta());
        });

        teste("atraso de 16 minutos cobra 1 hora iniciada a 150% do preço/hora", () -> {
            Cenario c = new Cenario();
            alugarCarro10h(c);
            c.relogio.avancar(Duration.ofHours(10).plusMinutes(16));
            Locacao l = c.financeiro.desalugarPorCliente(1, CPF_ANA);
            igual(new BigDecimal("72.75"), l.getMulta());
            igual(new BigDecimal("557.75"), l.getValorFinal());
        });

        teste("atraso de 1h30 cobra 2 horas iniciadas", () -> {
            Cenario c = new Cenario();
            alugarCarro10h(c);
            c.relogio.avancar(Duration.ofHours(11).plusMinutes(30));
            Locacao l = c.financeiro.desalugarPorCliente(1, CPF_ANA);
            igual(new BigDecimal("145.50"), l.getMulta());
            igual(new BigDecimal("630.50"), l.getValorFinal());
        });

        teste("veículo volta a ficar disponível mesmo com multa", () -> {
            Cenario c = new Cenario();
            alugarCarro10h(c);
            c.relogio.avancar(Duration.ofHours(30));
            c.financeiro.desalugarPorCliente(1, CPF_ANA);
            verdadeiro(c.carro.isDisponivel(), "veículo deve voltar a ficar disponível");
        });

        teste("locação já encerrada não pode ser encerrada de novo", () -> {
            Cenario c = new Cenario();
            Locacao l = alugarCarro10h(c);
            c.financeiro.desalugarPorCliente(1, CPF_ANA);
            lanca(IllegalStateException.class, () -> l.encerrar(LocalDateTime.now(), BigDecimal.ZERO));
        });
    }

    private static void testesMelhoria10() {
        teste("listar devolve uma cópia: mudanças posteriores não alteram a lista já obtida", () -> {
            Cenario c = new Cenario();
            java.util.List<Veiculo> antes = c.veiculos.listar();
            c.veiculos.remover(c.caminhao);
            igual(2, antes.size());
            igual(1, c.veiculos.listar().size());
            lanca(UnsupportedOperationException.class, () -> antes.add(c.caminhao));

            java.util.List<Cliente> clientesAntes = c.clientes.listar();
            c.financeiro.removerCliente(c.ana);
            igual(1, clientesAntes.size());
            igual(0, c.clientes.listar().size());
        });

        teste("buscas por dado nulo devolvem null nos dois repositórios", () -> {
            Cenario c = new Cenario();
            igual(null, c.clientes.buscarPorCpf(null));
            igual(null, c.clientes.buscarPorCnh(null));
            igual(null, c.veiculos.buscarPorPlaca(null));
        });
    }
}
