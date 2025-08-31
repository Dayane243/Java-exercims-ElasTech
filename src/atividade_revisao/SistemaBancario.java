package atividade_revisao;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaBancario {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Integer> contas = new ArrayList<>();
        ArrayList<Double> saldos = new ArrayList<>();
        int opcao;

        do {
            System.out.println("===== MENU BANCO =====");
            System.out.println("1 - Criar nova conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Ver saldo de uma conta");
            System.out.println("5 - Listar todas as contas");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Qual número da nova conta? ");
                    int numConta = sc.nextInt();

                    if (contas.contains(numConta)) {
                        System.out.println("Essa conta já existe!");
                    } else {
                        contas.add(numConta);
                        System.out.print("Qual seu nome? ");
                        nomes.add(sc.next());
                        saldos.add(0.0);
                        System.out.println("Conta criada com sucesso!");
                    }
                    break;

                case 2: 
                    System.out.print("Qual número da conta? ");
                    int contaDep = sc.nextInt();

                    if (!contas.contains(contaDep)) {
                        System.out.println("Conta não encontrada!");
                    } else {
                        int indice = contas.indexOf(contaDep); // pega a posição da conta
                        System.out.print("Qual valor deseja depositar? ");
                        double valorDep = sc.nextDouble();

                        double saldoAtual = saldos.get(indice);
                        saldos.set(indice, saldoAtual + valorDep);

                        System.out.println("Depósito realizado com sucesso!");
                    }
                    break;

                case 3: 
                    System.out.print("Qual número da conta? ");
                    int contaSaq = sc.nextInt();

                    if (!contas.contains(contaSaq)) {
                        System.out.println("Conta não encontrada!");
                    } else {
                        int indice = contas.indexOf(contaSaq);
                        System.out.print("Qual valor deseja sacar? ");
                        double valorSaq = sc.nextDouble();

                        double saldoAtual = saldos.get(indice);
                        if (valorSaq > saldoAtual) {
                            System.out.println("Saldo insuficiente!");
                        } else {
                            saldos.set(indice, saldoAtual - valorSaq);
                            System.out.println("Saque realizado com sucesso!");
                        }
                    }
                    break;

                case 4: 
                    System.out.print("Digite o número da conta: ");
                    int contaSaldo = sc.nextInt();

                    if (!contas.contains(contaSaldo)) {
                        System.out.println("Conta não encontrada!");
                    } else {
                        int indice = contas.indexOf(contaSaldo);
                        System.out.println("Nome: " + nomes.get(indice));
                        System.out.println("Saldo: R$ " + saldos.get(indice));
                    }
                    break;

                case 5: 
                    System.out.println("=== Todas as Contas ===");
                    for (int i = 0; i < contas.size(); i++) {
                        System.out.println("Conta: " + contas.get(i) +
                                           " | Nome: " + nomes.get(i) +
                                           " | Saldo: R$ " + saldos.get(i));
                    }
                    break;

                case 6:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 6);

        sc.close();
    }
}