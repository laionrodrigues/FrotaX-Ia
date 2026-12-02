<div align="center">

<img src="src/imagens/Logo.png" alt="FrotaX" width="160">

# 🚗 FrotaX

**Sistema de gestão de frota e locação de veículos feito em Java + Swing**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Interface-Swing-5382A1?style=for-the-badge)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow?style=for-the-badge)

</div>

---

## 📌 Sobre o projeto

O **FrotaX** é um sistema desktop para uma locadora controlar a frota, os clientes e os aluguéis.
Foi desenvolvido como projeto acadêmico no **2º período de Engenharia de Software**, com o objetivo de praticar **Programação Orientada a Objetos** em um sistema com cara de produto real.

## ✨ Funcionalidades

- 🔐 **Login** de acesso ao sistema
- 🚙 **Veículos**: cadastro, listagem e remoção de carros, motos, camionetes e caminhões
- 👤 **Clientes**: cadastro com validação real de **CPF** e **CNH**, listagem e remoção
- 🧾 **Locação**: simulação do valor e aluguel de um veículo para um cliente
- 🔁 **Devolução**: encerramento do aluguel, que deixa o veículo disponível de novo
- 💰 **Financeiro**: visão dos veículos e dos clientes com aluguel ativo

## 📏 Regras de negócio

| Regra | Valor |
|---|---|
| Idade mínima do cliente | 21 anos |
| Tempo mínimo de locação | 6 horas |
| Ano do veículo aceito | de 6 anos atrás até o próximo ano |
| Locações por cliente | 1 ativa por vez |
| Placa | formato antigo `AAA1234` ou Mercosul `AAA1A23` |
| CPF e CNH | CPF e CNH não podem se repetir entre clientes |
| Devolução | tolerância de 15 min; depois, cada hora iniciada de atraso custa 150% do preço/hora |
| Remoção | não é possível remover cliente ou veículo com aluguel ativo |

**Preço base por hora**

| Tipo | Preço/hora |
|---|---|
| 🏍️ Moto | R$ 25,00 |
| 🚗 Carro | R$ 50,00 |
| 🛻 Camionete | R$ 200,00 |
| 🚛 Caminhão | R$ 350,00 |

> 💡 **Desconto por idade do veículo:** cada ano de uso dá **1% de desconto** no preço da hora.
> Exemplo: um carro de 3 anos sai por R$ 48,50/h em vez de R$ 50,00/h.

## 🧠 Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Encapsulamento** | Atributos `private` com validação nos `set` (ex.: `Cliente`, `Veiculo`) |
| **Herança** | `Carro`, `Moto`, `Camionete` e `Caminhao` herdam de `Veiculo` |
| **Classe abstrata** | `Veiculo` não pode ser instanciada diretamente |
| **Interfaces** | `Alugavel`, `Repositorio<T>` e `CalculadoraAluguel` |
| **Generics** | `Repositorio<T>`, usado por `GerenciadorCliente` e `GerenciadorVeiculo` |
| **Tratamento de exceções** | `IllegalArgumentException` e `IllegalStateException` exibidas nas telas |
| **Separação em camadas** | `modelo` → `service` → `visao` |

## 🗂️ Estrutura

```
src/
├── interfaces/ → interfaces (Alugavel, Repositorio, CalculadoraAluguel)
├── modelo/    → entidades (Veiculo, Carro, Moto, Cliente, Locacao...)
├── service/   → regras de negócio (gerenciadores e Financeiro)
├── util/      → validações e formatações (CPF, CNH, placa, moeda)
├── visao/     → telas Swing e o tema visual (Tema.java)
├── imagens/   → logo e imagens das telas
└── teste/     → Main para testes rápidos sem interface
```

### Diagrama de classes

```mermaid
classDiagram
    direction TB

    class Alugavel {
        <<interface>>
        +getPrecoBase() BigDecimal
        +getAnoFabricacao() int
        +isDisponivel() boolean
        +setDisponivel(boolean) void
    }

    class Veiculo {
        <<abstract>>
        -int id
        -String placa
        -String tipo
        -String marca
        -String modelo
        -int anoFabricacao
        -BigDecimal precoBase
        -boolean disponivel
        +Veiculo(placa, marca, modelo, anoFabricacao, precoBase)
        +getTipo()* String
        +criar(tipo, placa, marca, modelo, anoFabricacao)$ Veiculo
        +getId() int
        +getPlaca() String
        +getTipo() String
        +getMarca() String
        +getModelo() String
        +getAnoFabricacao() int
        +getPrecoBase() BigDecimal
        +isDisponivel() boolean
        +setDisponivel(boolean) void
    }

    class Carro {
        +Carro(placa, marca, modelo, anoFabricacao)
    }
    class Moto {
        +Moto(placa, marca, modelo, anoFabricacao)
    }
    class Camionete {
        +Camionete(placa, marca, modelo, anoFabricacao)
    }
    class Caminhao {
        +Caminhao(placa, marca, modelo, anoFabricacao)
    }

    class Cliente {
        -int IDADE_MINIMA$
        -int id
        -String nome
        -String sobrenome
        -LocalDate dataNascimento
        -String cpf
        -String cnh
        +Cliente(nome, sobrenome, dataNascimento, cpf, cnh)
        +getId() int
        +getNomeCompleto() String
        +getDataNascimentoFormatada() String
        +getCpf() String
        +getCnh() String
    }

    class Locacao {
        -int HORAS_MINIMAS$
        -Cliente cliente
        -Veiculo veiculo
        -int horasAlugadas
        -BigDecimal valorTotal
        -LocalDateTime inicio
        -LocalDateTime devolucao
        -BigDecimal multa
        -boolean ativo
        +Locacao(cliente, veiculo, horasAlugadas, valorTotal, inicio)
        +getHorasAlugadas() int
        +getValorTotal() BigDecimal
        +isAtiva() boolean
        +getPrevisaoDevolucao() LocalDateTime
        +getValorFinal() BigDecimal
        +encerrar(devolucao, multa) void
    }

    class Repositorio~T~ {
        <<interface>>
        +adicionar(T item) void
        +remover(T item) void
        +listar() List~T~
    }

    class GerenciadorCliente {
        -List~Cliente~ clientes
        -int proximoId
        +adicionarCliente(Cliente) void
        +removerCliente(Cliente) void
        +buscarPorCpf(String) Cliente
        +listarClientes() List~Cliente~
    }

    class GerenciadorVeiculo {
        -List~Veiculo~ veiculos
        -int proximoId
        +adicionarVeiculo(Veiculo) void
        +removerVeiculo(Veiculo) void
        +listarVeiculos() List~Veiculo~
    }

    class CalculadoraAluguel {
        <<interface>>
        +calcularAluguel(Veiculo, Cliente, int horas) BigDecimal
    }

    class Financeiro {
        -GerenciadorCliente gerenciadorCliente
        -GerenciadorVeiculo gerenciadorVeiculo
        -List~Locacao~ locacoes
        +calcularAluguel(Veiculo, Cliente, int horas) BigDecimal
        +calcularAluguelPorDados(idVeiculo, placa, idCliente, cpf, horas) BigDecimal
        +alugar(idVeiculo, placa, idCliente, cpf, horas) Locacao
        +desalugarPorCliente(idCliente, cpf) Locacao
        +buscarLocacaoAtivaPorCliente(Cliente) Locacao
        +listarLocacoes() List~Locacao~
    }

    class Validador {
        <<utility>>
        +validarCPF(String)$ boolean
        +validarCNH(String)$ boolean
    }

    class VerificarString {
        <<utility>>
        +formatarPrimeiraLetraMaiuscula(String)$ String
        +formatarMoedaReal(BigDecimal)$ String
        +validarPlaca(String)$ boolean
    }

    Alugavel <|.. Veiculo
    Veiculo <|-- Carro
    Veiculo <|-- Moto
    Veiculo <|-- Camionete
    Veiculo <|-- Caminhao

    Repositorio <|.. GerenciadorCliente
    Repositorio <|.. GerenciadorVeiculo
    CalculadoraAluguel <|.. Financeiro

    Locacao "*" --> "1" Cliente
    Locacao "*" --> "1" Veiculo
    Financeiro "1" o-- "*" Locacao
    Financeiro --> GerenciadorCliente
    Financeiro --> GerenciadorVeiculo
    GerenciadorCliente "1" o-- "*" Cliente
    GerenciadorVeiculo "1" o-- "*" Veiculo

    Cliente ..> Validador
    Veiculo ..> VerificarString
```

## ▶️ Como executar

**Pré-requisitos:** JDK compatível com o configurado no projeto (`nbproject/project.properties`) e Apache NetBeans.

1. Clone o repositório
   ```bash
   git clone https://github.com/laionrodrigues/frotax.git
   ```
2. Abra a pasta no **NetBeans** (*File → Open Project*)
3. Rode o projeto (**F6**). A classe principal é `visao.TelaLoguin`
4. Entre com:

   | Login | Senha |
   |---|---|
   | `admin` | `admin` |

## 🎨 Identidade visual

O visual é definido em um só lugar, `visao/Tema.java`, e cada tela o aplica com uma linha no fim do construtor (`Tema.aplicar(this, "Título")`), sem mexer no código gerado pelo editor visual do NetBeans.

A marca é monocromática (pantera preta do logo e veículos em tons de cinza sobre fundo branco), então a paleta é **grafite** `#1B1D21` com cinzas neutros, e cores só para status: verde (disponível), vermelho (alugado) e âmbar (em aluguel). Tipografia: **Segoe UI**.

- Botões arredondados: principal (grafite), secundário (contornado) e de remoção (vermelho).
- Tabelas com cabeçalho, linhas alternadas, seleção visível e selos de status coloridos.
- O menu principal mostra cartões com dados reais (veículos, disponíveis, alugados, clientes e locações ativas).
- As janelas podem ser redimensionadas: o conteúdo fica centralizado e ganha rolagem em telas menores.

## 🧪 Testes

Os testes ficam em `src/teste/Testes.java` e não precisam de nenhuma biblioteca. Compile o projeto e execute a classe `teste.Testes` (com `src` no classpath, para as imagens serem encontradas). O programa termina com código 1 se algum teste falhar.

## 🚧 Próximos passos

- [ ] Persistência dos dados em arquivo (CSV), para não perder tudo ao fechar
- [x] Registrar data de início e devolução da locação (com multa por atraso)
- [x] Impedir a remoção de veículo ou cliente com aluguel ativo
- [ ] Editar clientes e veículos
- [ ] Validar categoria e validade da CNH conforme o tipo de veículo
- [ ] Relatório de faturamento

## 👥 Autores

| [<img src="https://github.com/laionrodrigues.png" width="80"><br>**Laion Rodrigues**](https://github.com/laionrodrigues) | **Matheus Rosa** |
|:---:|:---:|

---

<div align="center">
Projeto acadêmico · Engenharia de Software · 2º período
</div>
