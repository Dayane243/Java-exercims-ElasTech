package loops_aula;

import java.util.Scanner;

public class CaixaMercado {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Bem-vindo ao mercado, digite o preço das suas compras!");
		double acumulador = 0;
		double valores = 1;
		
		while(valores != 0) {
			valores = sc.nextDouble();
			acumulador = valores + acumulador;
		}
		System.out.printf("Total da compra: R$ %.2f%n", acumulador);
		sc.close();
	}

}
