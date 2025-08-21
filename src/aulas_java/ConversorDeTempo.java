package aulas_java;

public class ConversorDeTempo {

	public static void main(String[] args) {
		int segundos = 200;
		
		int conversor = segundos /60;
		int resto = segundos % 60;
		
		System.out.println("200 segundos correspondem a "+ conversor + " e " + resto + " segundos"); 
	} 

}
