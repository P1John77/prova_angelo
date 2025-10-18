package SistemaBancario;


public abstract class Conta {
    private String agencia;
    private String numero;
    private double saldo;
    private Cliente cliente;

    public Conta(String agencia, String numero, double saldo, Cliente cliente) {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldo;
        this.cliente = cliente;
    }

    // Getters
    public String getAgencia() { return agencia; }
    public String getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public Cliente getCliente() { return cliente; }


    public void setSaldo(double saldo) { this.saldo = saldo; }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
            return true;
        }
        System.out.println("Saldo insuficiente para saque!");
        return false;
    }

    public boolean transferir(double valor, Conta destino) {
        if (sacar(valor)) {
            destino.depositar(valor);
            System.out.println("Transferência de R$ " + valor + " para conta " + destino.getNumero() + " realizada!");
            return true;
        }
        return false;
    }
}