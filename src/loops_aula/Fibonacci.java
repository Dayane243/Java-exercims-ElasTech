package loops_aula;

public class Fibonacci {

	public static void main(String[] args) {
		
		int anterior = 0;
		int penultimo = 1;
		
		for(int i = 1; i<= 15; i++) {
			System.out.println(anterior);
			int proximo = anterior +penultimo;
			anterior = penultimo;
			penultimo = proximo;
			
		}

	}
}