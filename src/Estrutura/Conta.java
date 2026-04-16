package Estrutura;

public class Conta {
    private int numeroDaConta;
    private Cliente cliente;
    private double saldo;

    public Conta(int numeroDaConta, Cliente cliente, double saldoInicial) {
        this.numeroDaConta = numeroDaConta;
        this.cliente = cliente;
        this.saldo = saldoInicial;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public void setNumeroDaConta(int numeroDaConta) {
        this.numeroDaConta = numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double deposito){
        if (deposito > 0) {
            saldo += deposito;
            System.out.println("Deposito realizado com sucesso!");
        } else {
            System.out.println("Valor ínvalido");
        }
    }

    public void sacar(double saque){
        if (saque > 0 && saque <= saldo) {
            saldo -= saque;
            System.out.println("Saque realizado com sucesso!");
        }
        else {
            System.out.println("Valor ínvalido");
        }
    }

    public void exibirSaldo(){
        System.out.println("Seu saldo atual é de: R$" + saldo);
    }
}

