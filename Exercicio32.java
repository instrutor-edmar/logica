// Crie uma função recursiva que receba um número inteiro positivo N e calcule o somatório dos números de 1 a N.

import java.util.Scanner;

public class Exercicio32 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 

		//escreva seu código aqui
		 int numero = input.nextInt();
		 int somatorio = calcularSomatorio(numero);
		 System.out.println(somatorio);


		
		input.close();
	}
	
	public static int calcularSomatorio(int n) {
		if (n == 0) {
			return 0;
		} else {
			return n + calcularSomatorio(n - 1);
		}
	}
	
}