package Estrutura;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Banco banco = new Banco("Banco DEV");

        int opcao = 0;

        while (opcao != 7) {
            System.out.println("""
                    \nBem vindo ao Banco
                    Menu de Opções:
                    1 - Criar conta
                    2 - Depositar
                    3 - Sacar
                    4 - Exibir saldo
                    5 - Listar contas
                    6 - Render juros da poupança
                    7 - Sair
                    """);
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do cliente: ");
                    String nome = leitor.nextLine();

                    System.out.print("CPF: ");
                    String cpf = leitor.nextLine();

                    Cliente cliente = new Cliente(nome, cpf);

                    System.out.print("Número da conta: ");
                    int numero = leitor.nextInt();

                    System.out.print("Saldo inicial: ");
                    double saldo = leitor.nextDouble();

                    System.out.println("Tipo de conta (1 - Corrente / 2 - Poupança): ");
                    int tipo = leitor.nextInt();
                    leitor.nextLine();

                    if (tipo == 1) {
                        System.out.print("Limite da conta: ");
                        double limite = leitor.nextDouble();
                        leitor.nextLine();

                        ContaCorrente cc = new ContaCorrente(numero, cliente, saldo, limite);
                        banco.adicionarConta(cc);

                    } else if (tipo == 2) {
                        ContaPoupanca cp = new ContaPoupanca(numero, cliente, saldo);
                        banco.adicionarConta(cp);
                    } else {
                        System.out.println("Tipo inválido.");
                    }
                    break;

                case 2:
                    System.out.print("Número da conta: ");
                    int numDeposito = leitor.nextInt();

                    Conta contaDep = banco.buscarConta(numDeposito);

                    if (contaDep != null) {
                        System.out.print("Valor do depósito: ");
                        double valor = leitor.nextDouble();
                        contaDep.depositar(valor);
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 3:
                    System.out.print("Número da conta: ");
                    int numSaque = leitor.nextInt();

                    Conta contaSaq = banco.buscarConta(numSaque);

                    if (contaSaq != null) {
                        System.out.print("Valor do saque: ");
                        double valor = leitor.nextDouble();
                        contaSaq.sacar(valor);
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("Número da conta: ");
                    int numSaldo = leitor.nextInt();

                    Conta contaSaldo = banco.buscarConta(numSaldo);

                    if (contaSaldo != null) {
                        contaSaldo.exibirSaldo();
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 5:
                    banco.listarContas();
                    break;

                case 6:
                    System.out.print("Número da conta: ");
                    int numJuros = leitor.nextInt();

                    Conta contaJuros = banco.buscarConta(numJuros);

                    if (contaJuros instanceof ContaPoupanca) {
                        ContaPoupanca cp = (ContaPoupanca) contaJuros;
                        cp.renderJuros();
                    } else {
                        System.out.println("Essa conta não é poupança.");
                    }
                    break;

                case 7:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        }

        leitor.close();
    }
}
