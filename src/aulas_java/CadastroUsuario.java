package aulas_java;

public class CadastroUsuario {

	public static void main(String[] args) {
		String nome = "Dayane";
		String idade = "20";
		String salario = "1800";
		
		int idadeFormat = Integer.parseInt(idade);
		double salarioFormat = Double.parseDouble(salario);
		
		String msg = String.format("Usuario: " + nome + " Idade: " + idadeFormat + " Salario: " + "%.2f", salarioFormat );
		System.out.println(msg);		

	}

}
