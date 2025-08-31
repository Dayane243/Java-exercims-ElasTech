package aulas_java;
import java.util.Scanner;
public class Condicionais {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		//APROVAÇÃO DO ALUNO
		//System.out.println("Qual foi a nota?");
		//double nota = sc.nextDouble();
		
		//if(nota >= 7.0) {
		//	System.out.println("Foi aprovado");
		//}else {
		//	System.out.println("Reprovado");
		//}
		
		//sc.close();
			
		//ANALISA NÚMERO
		
		//System.out.println("Escreva um número");
		//int numero = sc.nextInt();
		
		//if(numero >= 1) {
		//	System.out.println("Número positivo");
		//}else if (numero < 0) {
		//	System.out.println("Número negativo");
		//}else {
		//	System.out.println("Número 0");
		//}
		
		//CALCULA DESCONTO
		//System.out.println("Qual é o preço");
		//double preco = sc.nextDouble();
		
		//if (preco >= 200.0) {
		//	double desconto = preco - (preco * 0.15);
		//	System.out.printf("O valor com desconto é de " + "%.2f", desconto);
		//}else {
		//	System.out.println("Preço normal");
		//}
		
		//DEFINE CATEGORIA
		
		//System.out.println("Qual sua idade?");
		//int idade = sc.nextInt();
		
		//if(idade >= 0 && idade <= 12 ) {
		//	System.out.println("Criança");
		//}else if (idade >= 13 && idade <= 17) {
		//	System.out.println("Adolecente");
		//}else if (idade >= 18 && idade <= 59) {
		//	System.out.println("Adulto");
		//}else if(idade < 0) {
		//	System.out.println("Idade Incorreta");
		//}else {
		//	System.out.println("Idoso");
		//}
		
		String usuarioCorreto = "admin";
		String senhaCorreta = "java123";
		
		System.out.println("Usuario:");
		String usuarioDigitado = sc.next();
		System.out.println("Senha:");
		String senhaDigitado = sc.next();
		
		if (usuarioDigitado.equals(usuarioCorreto) && senhaDigitado.equals(senhaCorreta)) {
			System.out.println("Acesso Autorizado");
		}else {
			System.out.println("acesso negado");
		}
		
		sc.close();
	}

}
