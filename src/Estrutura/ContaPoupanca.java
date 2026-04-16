package Estrutura;

public class ContaPoupanca extends Conta {
    private double juros = 0.05;

    public ContaPoupanca(int numeroDaConta, Cliente cliente, double saldoInicial) {
        super(numeroDaConta, cliente, saldoInicial);
    }

    public void renderJuros() {
        double novoSaldo = getSaldo() + (getSaldo() * juros);
        setSaldo(novoSaldo);
        System.out.println("Juros aplicados. Novo saldo: R$" + getSaldo());
    }
}
