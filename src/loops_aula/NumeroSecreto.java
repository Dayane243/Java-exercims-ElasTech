package loops_aula;
import java.util.Scanner;
public class NumeroSecreto {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numeroSecreto = new java.util.Random().nextInt(100) + 1;
		System.out.println("Tente adivinhar o número secreto entre 1 e 100");
		int numeroDigitado;
		
		do {
			numeroDigitado = sc.nextInt();
			if(numeroDigitado > 100 || numeroDigitado < 1) {
				System.out.println("Número invalido");
			}else if (numeroDigitado > numeroSecreto) {
				System.out.println("O número secreto é menor que esse número");
			}else if(numeroDigitado < numeroSecreto) {
				System.out.println("O número secreto é maior que esse número");
			}
		}while(numeroDigitado != numeroSecreto);
		
		System.out.println("Parabéns");
		sc.close();

	}
}
