package Estrutura;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome){
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<Conta> getContas() {
        return contas;
    }

    public void adicionarConta(Conta conta) {
        if (buscarConta(conta.getNumeroDaConta()) != null) {
            System.out.println("Já existe uma conta com esse número!");
        } else {
            contas.add(conta);
            System.out.println("Conta adicionada com sucesso!");
        }
    }

    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
        } else {
            for (Conta conta : contas) {
                System.out.println("----------------------------");
                System.out.println("Conta: " + conta.getNumeroDaConta());
                System.out.println("Cliente: " + conta.getCliente().getNome());
                System.out.println("Saldo: R$ " + conta.getSaldo());
            }
        }
    }

    public Conta buscarConta(int numeroDaConta) {
        for (Conta conta : contas) {
            if (conta.getNumeroDaConta() == numeroDaConta) {
                return conta;
            }
        }
        return null;
    }
}

