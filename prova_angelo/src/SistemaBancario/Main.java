package SistemaBancario;

import SistemaBancario.CalculadorDeImpostos;
import SistemaBancario.Cliente;
import SistemaBancario.ContaCorrente;
import SistemaBancario.ContaPoupanca;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA BANCÁRIO ===\n");

        // Criar cliente
        Cliente cliente1 = new Cliente("João Silva", "123.456.789-00");

        // Criar contas
        ContaCorrente cc = new ContaCorrente("001", "12345-6", 1000.0, cliente1);
        ContaPoupanca cp = new ContaPoupanca("001", "78910-1", 500.0, cliente1);

        // Associar contas ao cliente
        cliente1.adicionarConta(cc);
        cliente1.adicionarConta(cp);

        // Demonstrar operações
        System.out.println("\n=== OPERAÇÕES BANCÁRIAS ===");

        // Depósito
        cc.depositar(200.0);

        // Saque com taxa (polimorfismo)
        cc.sacar(100.0);

        // Saque sem taxa (polimorfismo)
        cp.sacar(50.0);

        // Transferência
        cc.transferir(150.0, cp);

        // Listar contas atualizadas
        cliente1.listarContas();

        // Demonstrar interface Tributavel
        System.out.println("\n=== CÁLCULO DE IMPOSTOS ===");
        CalculadorDeImpostos calculador = new CalculadorDeImpostos();
        calculador.calcularImposto(cc); // Só funciona com ContaCorrente

        // Tentar calcular imposto da poupança (não compila - comentado)
        // calculador.calcularImposto(cp); // ERRO: cp não implementa Tributavel

        System.out.println("\n=== SISTEMA FINALIZADO ===");
    }
}