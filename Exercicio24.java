/* Escreva um programa para ler a altura, peso e gênero para calcular o IMC.
*/

import java.util.Scanner;

public class Exercicio24 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		int genero;
		double altura, pesoIdeal = 0, peso, imc;
		
		System.out.print("Digite o sexo (1 - feminino, 2 - masculino): ");
		genero = input.nextInt();
		
		System.out.print("Digite a altura: ");
		altura = input.nextDouble();
		
		System.out.print("Digite o peso: ");
		peso = input.nextDouble();
		
		if (genero == 1) {
			pesoIdeal = (62.1 * altura) - 44.7;
		} else if (genero == 2) {
			pesoIdeal = (72.7 * altura) - 58;
		}
		
		imc = peso / (altura * altura);
		
		System.out.printf("IMC: %.2f%n", imc);
		System.out.printf("Peso Ideal: %.2f kg%n", pesoIdeal);
		
		input.close();
	}
}