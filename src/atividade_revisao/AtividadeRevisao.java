package atividade_revisao;
import java.util.ArrayList;
import java.util.Scanner;

public class AtividadeRevisao {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		Exercício 1
		
//		String nome = "Francisca";
//		int idade = 20;
//		double altura = 1.63;
		
//
//		Exercício 2 
		
//		System.out.println("Bem-vindo a OPERAÇÕES ARITIMÉTICAS");
//		System.out.println("Escreva um número inteiro:");
//		int numA = sc.nextInt();
//		System.out.println("Escreva outro número inteiro:");
//		int numB = sc.nextInt();
//		int escolha;
//		
//		do {
//			System.out.println("\nQual operação você deseja executar?\n");
//			System.out.println("1 - Soma\n2 - Subtração\n3 - Divisão\n4 - Sair do Programa");
//			escolha = sc.nextInt();
//			
//			switch (escolha) {
//				case 1:
//					System.out.printf("A soma de %d + %d é igual a %d\n\n", numA, numB, numA+numB);
//					break;
//				case 2:
//					System.out.printf("A subtração de %d - %d é igual a %d\n\n", numA, numB, numA-numB);
//					break;
//				case 3:
//					System.out.printf("A soma de %d / %d é igual a %d\n\n", numA, numB, numA/numB);
//					break;
//				default:
//					System.out.println("Tente novamente");
//					break;
//			}
//				
//		}while(escolha != 0);
//		
//		
		
		
//		Exercício 3
		
//		int idadeB;
//		
//		do {
//			System.out.println("Qual a sua idade?");
//			idadeB = sc.nextInt();
//	
//			if (idadeB > 100 || idadeB < 0) {
//				System.out.println("Idade invalida, tente novamente");
//			}else if (idadeB < 18){
//				System.out.println("Você é menor de idade");
//			}else {
//				System.out.println("você é maior de idade");
//			}
//			
//		}while(idadeB > 100 || idadeB < 0);
//	
		

//		Exercício 4	
		
		System.out.println("Digite um número para saber o dia da semana");
		int dia = sc.nextInt();
		
		switch(dia) {
			case 1:
				System.out.println("Hoje é Segunda-feira");
				break;
			case 2:
				System.out.println("Hoje é Terça-feira");
				break;
			case 3:
				System.out.println("Hoje é Quarta-feira");
				break;
			case 4:
				System.out.println("Hoje é Quinta-feira");
				break;
			case 5:
				System.out.println("Hoje é Sexta-feira");
				break;
			case 6:
				System.out.println("Hoje é Sabádo");
				break;
			case 7:
				System.out.println("Hoje é Domingo");
				break;
			default:
				System.out.println("Dia Invalido");
				break;
		}
		
		
		
		
//		Exercício 5	
		
		System.out.println("Agora vamos ver os números de 1 a 20");
		
		for(int i = 1; i <= 20; i ++) {
			
			String parImpar;
			
			if(i % 2 == 0) {
				parImpar = "Par";
			}else {
				parImpar = "Ímpar";
			}
			
			System.out.println(i + " - " + parImpar);
		}
		
		
//		Exercício 6 
		int numeros;
		int acumular = 0;
		
		do {
			System.out.println("Digite alguns números para somar, para parar digite 0");
			numeros = sc.nextInt();
			acumular = numeros + acumular;
			System.out.println(acumular);
		}while(numeros != 0);
		
		System.out.println(acumular);
		
		
//		Exercício 7 	
		int[] numerosArray = new int [5];
		int somar = 0;
		
		for (int i = 0; i < numerosArray.length; i++) {
			System.out.println("Digite um número para o array");
			numerosArray[i] = sc.nextInt();
		}
		
		for(int i = 0; i < numerosArray.length; i++) {
			somar = somar + numerosArray[i];
		}
		
		System.out.println(somar);
		
		
//		Exercício 8 
		
		ArrayList<String> nomes = new ArrayList<>();
		
		String nome;
		
		for(int i = 0; i<5; i++) {
			System.out.println("Digite um nome:");
			nome = sc.next();
			nomes.add(nome);
		}
		System.out.println("Digite um nome para verificação");
		String nomeA = sc.next();
		if(nomes.contains(nomeA)) {
			System.out.println("O Array já lista esse nome");
		}else {
			System.out.println("O array não lista esse nome");
		}
		
//		Exercício 9  
		int[] numeros1 = {10, 55, 32, 90, 60, 7, 120, 45, 88, 3};

        System.out.println("Números maiores que 50:");
        for (int i = 0; i < numeros1.length; i++) {
            if (numeros1[i] > 50) {
                System.out.println(numeros1[i]);
            }
        }

		sc.close();
	}

}
