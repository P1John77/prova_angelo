package SistemaBancario;

public class CalculadorDeImpostos {
    public void calcularImposto(Tributavel tributavel) {
        double imposto = tributavel.getValorImposto();
        System.out.println("Imposto a pagar: R$ " + imposto);
    }
}
