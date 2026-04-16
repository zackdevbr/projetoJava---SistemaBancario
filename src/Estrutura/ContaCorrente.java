package Estrutura;

public class ContaCorrente extends Conta{
    private double limite;

    public ContaCorrente(int numeroDaConta, Cliente cliente, double saldoInicial, double limite) {
        super(numeroDaConta, cliente, saldoInicial);
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public void sacar(double saque) {
        if (saque > 0 && saque <= (getSaldo() + limite)) {
            double novoSaldo = getSaldo() - saque;
            setSaldo(novoSaldo);

            if (novoSaldo >= 0) {
                System.out.println("Saque realizado com sucesso!");
            } else {
                System.out.println("Saque realizado usando o limite da conta.");
            }
        } else {
            System.out.println("Operação inválida, limite indisponível.");
        }
    }
}
