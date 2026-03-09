// Faça uma função recursiva que calcule e retorne o fatorial de um número inteiro N.

import java.util.Scanner;

public class Exercicio30 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 

		//escreva seu código aqui
		 int numero = input.nextInt();
		 int fatorial = calcularFatorial(numero);
		 System.out.println(fatorial);

		
		input.close();
	}
	
	public static int calcularFatorial(int n) {
		if (n == 0) {
			return 1;
		} else {
			return n * calcularFatorial(n - 1);
		}
	}
	
}