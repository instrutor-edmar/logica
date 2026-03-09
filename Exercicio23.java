/*
 Escreva um programa para ler o número de lados de um polígono regular e a medida do lado (em cm).
 * Calcular e imprimir o seguinte:
 * Se o número de lados for igual a 3 escrever TRIÂNGULO e o valor da área.
 * Se o número de lados for igual a 4 escrever QUADRADO e o valor da sua área.
 * Se o número de lados for igual a 5 escrever PENTÁGONO. 
*/

import java.util.Scanner;

public class Exercicio23 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		//escreva seu código aqui
		 int numeroLados = input.nextInt();
		 double medidaLado = input.nextDouble();
		 if (numeroLados == 3) {
		 	double areaTriangulo = (Math.sqrt(3) / 4) * Math.pow(medidaLado, 2);
		 	System.out.println("TRIÂNGULO");
		 	System.out.println(areaTriangulo);
		 } else if (numeroLados == 4) {
		 	double areaQuadrado = Math.pow(medidaLado, 2);
		 	System.out.println("QUADRADO");
		 	System.out.println(areaQuadrado);
		 } else if (numeroLados == 5) {
		 	System.out.println("PENTÁGONO");
		 } else {
		 	System.out.println("Número de lados inválido");
		 }
		
		input.close();
	}
}