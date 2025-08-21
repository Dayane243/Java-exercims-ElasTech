package aulas_java;

public class CalculadoraIMC {

	public static void main(String[] args) {
		String peso = "78.5";
		String altura = "1.82";
		
		double pesoA = Double.parseDouble(peso);
		double alturaA = Double.parseDouble(altura);
		
		double formula = pesoA / (alturaA * alturaA);
		
		System.out.printf("%.2f", formula);

	}

}
