// Faça um programa que receba um número inteiro entre 1 e 7 e informe o dia da semana correspondente (1 = domingo, 2 = segunda).

import java.util.Scanner;

public class Exercicio11 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 

		 //escreva seu código aqui
		 int numero = input.nextInt();
		 switch (numero) {
		 	case 1:
		 		System.out.println("Domingo");
		 		break;
		 	case 2:
		 		System.out.println("Segunda");
		 		break;
		 	case 3:
		 		System.out.println("Terça");
		 		break;
		 	case 4:
		 		System.out.println("Quarta");
		 		break;
		 	case 5:
		 		System.out.println("Quinta");
		 		break;
		 	case 6:
		 		System.out.println("Sexta");
		 		break;
		 	case 7:
		 		System.out.println("Sábado");
		 		break;
		 	default:
		 		System.out.println("Número inválido");
		 }
				
		input.close();
	}
}