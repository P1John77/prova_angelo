package SistemaBancario;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String cpf;
    private List<Conta> contas;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.contas = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public List<Conta> getContas() { return contas; }


    public void adicionarConta(Conta conta) {
        contas.add(conta);
        System.out.println("Conta " + conta.getNumero() + " adicionada ao cliente " + nome);
    }

    public void listarContas() {
        System.out.println("\n=== Contas do Cliente " + nome + " ===");
        for (Conta conta : contas) {
            System.out.println("Agência: " + conta.getAgencia() +
                    " | Número: " + conta.getNumero() +
                    " | Saldo: R$ " + conta.getSaldo() +
                    " | Tipo: " + conta.getClass().getSimpleName());
        }
    }
}