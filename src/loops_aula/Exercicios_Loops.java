package loops_aula;
import java.util.Scanner;
public class Exercicios_Loops {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
//1. A Tabuada Personalizada
		
		System.out.println("Digite um número inteiro para receber a tabuada: ");
		int numTabuada = sc.nextInt();
		
		for(int i = 0; i <= 10; i++) {
			int multiplica = numTabuada * i;
			System.out.printf("%d x %d = %d\n", numTabuada, i, multiplica);
		}
		
		
		
//2. Soma dos Números Pares
		
		int acumular = 0;
		
		for(int i = 2; i<=100; i+=2) {
			acumular = acumular + i;
		}
		
		System.out.println(acumular);
		
		
//3. Validação de Entrada

		int idade;
		do {
			System.out.println("Digite uma idade:");
			idade = sc.nextInt();
		}while(idade < 0 || idade > 100);
		
		System.out.println("obrigada");
		
		
//4. Contagem regressiva de 10 a 1 (while)

		int numSub = 10;
		
		while(numSub >= 1) {
			System.out.println(numSub);
			numSub = numSub-1;
		}
		
	
//5. Somar números até que o usuário digite 0 (do-while)
		int acumular2 = 0;
		int digito;
		do {
		System.out.println("Digite números parem serem somados, para parar digite 0:");
			digito = sc.nextInt();
			acumular2 = acumular2 + digito;
		}while(digito != 0);
		
		System.out.println(acumular2);
		
		sc.close();
	}

}
