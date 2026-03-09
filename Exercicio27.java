/* Escreva um programa que leia as medidas dos lados de um triângulo e escreva se ele é Equilátero, Isósceles ou Escaleno.
 * Triângulo Equilátero: possui os 3 lados iguais.
 * Triângulo Isósceles: possui 2 lados iguais.
 * Triângulo Escaleno: possui 3 lados diferentes. */

import java.util.Scanner;

public class Exercicio27 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		 //escreva seu código aqui
		 int lado1 = input.nextInt();
		 int lado2 = input.nextInt();
		 int lado3 = input.nextInt();
		 if (lado1 == lado2 && lado2 == lado3) {
		 	System.out.println("Equilátero");
		 } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
		 	System.out.println("Isósceles");
		 } else {
		 	System.out.println("Escaleno");
		 }
		 
		
		input.close();
	}
}