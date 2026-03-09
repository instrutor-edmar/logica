/* Acrescente as seguintes mensagens à solução da tarefa 14 conforme o caso.
 * Caso o número de lados seja inferior a 3 escrever NÃO É UM POLÍGONO.
 * Caso o número de lados seja superior a 5 escrever POLÍGONO NÃO IDENTIFICADO. */

import java.util.Scanner;

public class Exercicio25 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		 //escreva seu código aqui
		 int numeroLados = input.nextInt();
		 double medidaLado = input.nextDouble();
		 if (numeroLados < 3) {
		 	System.out.println("NÃO É UM POLÍGONO");
		 } else if (numeroLados == 3) {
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
		 	System.out.println("POLÍGONO NÃO IDENTIFICADO");
		 }
		
		input.close();
	}
}