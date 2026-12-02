package teste;

import modelo.*;
import service.Financeiro;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;

import java.time.LocalDate;

public class Main {
    static void main() {
        GerenciadorVeiculo gerenciadorVeiculos = new GerenciadorVeiculo();
        Carro carro = new Carro("HGD1234", "Carro", "Toyota", "Corolla",2023);
        gerenciadorVeiculos.adicionarVeiculo(carro);
        gerenciadorVeiculos.listarVeiculos();


        GerenciadorCliente gerenciadorCliente = new GerenciadorCliente();
        Cliente cliente = new Cliente("Matheus","Rosa", LocalDate.of(2000, 5, 10), "04903206009", "67821509566");
        System.out.println(cliente);
        gerenciadorCliente.adicionarCliente(cliente);
        gerenciadorCliente.buscarPorCpf("04903206009");
        gerenciadorCliente.listarClientes();

        Financeiro financeiro = new Financeiro(gerenciadorVeiculos, gerenciadorCliente);
        financeiro.alugar(1,"HGD1234",1,"04903206009",10);
    }
}
