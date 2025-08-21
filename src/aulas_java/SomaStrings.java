package aulas_java;

public class SomaStrings {

	public static void main(String[] args) {
		//atv1
		
		String soma1 = "15";
		String soma2 = "10";
		
		int somar1 = Integer.parseInt(soma1);
		int somar2 = Integer.parseInt(soma2);
		
		System.out.println("A soma de " + soma1 + " " + soma2 + " é " + (somar1 + somar2));
		
		//atv2
		
		String peso = "78.5";
		String altura = "1.82";
		
		double pesoA = Double.parseDouble(peso);
		double alturaA = Double.parseDouble(altura);
		
		double formula = pesoA / (alturaA * alturaA);
		
		System.out.printf("%.2f", formula);
		
		//atv3
		
		String nome = "Dayane";
		String idade = "20";
		String salario = "1800";
		
		int idadeFormat = Integer.parseInt(idade);
		double salarioFormat = Double.parseDouble(salario);
		
		String msg = String.format("Usuario: " + nome + " Idade: " + idadeFormat + " Salario: " + "%.2f", salarioFormat );
		System.out.println(msg);		

		//atv4
		
		String numeroInvalido = "123z";
		
        int numero = Integer.parseInt(numeroInvalido);

        System.out.println(numero);
        
        //atv 5
        
        String saldoConta = "500.75";
        String precoProduto = "499.99";
        String temCredito = "true";

        double saldoContaConvertido = Double.parseDouble(saldoConta);
        double precoProdutoConvertido = Double.parseDouble(precoProduto);
        boolean temCreditoConvertido = Boolean.parseBoolean(temCredito);

        System.out.println(saldoContaConvertido);
        System.out.println(precoProdutoConvertido);
        System.out.println(temCreditoConvertido);
	}

}
