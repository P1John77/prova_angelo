package SistemaBancario;

public class ContaCorrente extends Conta implements Tributavel {
    private static final double TAXA_SAQUE = 2.50;
    private static final double TAXA_IMPOSTO = 0.01; // 1%

    public ContaCorrente(String agencia, String numero, double saldo, Cliente cliente) {
        super(agencia, numero, saldo, cliente);
    }

    @Override
    public boolean sacar(double valor) {
        double valorTotal = valor + TAXA_SAQUE;
        if (super.sacar(valorTotal)) {
            System.out.println("Taxa de saque: R$ " + TAXA_SAQUE);
            return true;
        }
        return false;
    }

    @Override
    public double getValorImposto() {
        return getSaldo() * TAXA_IMPOSTO;
    }
}