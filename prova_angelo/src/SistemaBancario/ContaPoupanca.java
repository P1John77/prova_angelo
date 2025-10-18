package SistemaBancario;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(String agencia, String numero, double saldo, Cliente cliente) {
        super(agencia, numero, saldo, cliente);
    }

    @Override
    public boolean sacar(double valor) {
        // Conta poupança não tem taxa de saque
        return super.sacar(valor);
    }

    public void renderJuros(double taxa) {
        double juros = getSaldo() * taxa;
        depositar(juros);
        System.out.println("Juros de R$ " + juros + " aplicados na conta!");
    }
}