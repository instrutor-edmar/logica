// Faça um programa que receba um número inteiro entre 1 e 7 e informe o dia da semana correspondente (1 = domingo, 2 = segunda).

import java.util.Scanner;

public class Exercicio11 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 

		int dia;
		String nomeDia;
		
		System.out.print("Digite um número entre 1 e 7: ");
		dia = input.nextInt();
		
		switch (dia) {
			case 1:
				nomeDia = "domingo";
				break;
			case 2:
				nomeDia = "segunda";
				break;
			case 3:
				nomeDia = "terça";
				break;
			case 4:
				nomeDia = "quarta";
				break;
			case 5:
				nomeDia = "quinta";
				break;
			case 6:
				nomeDia = "sexta";
				break;
			case 7:
				nomeDia = "sábado";
				break;
			default:
				nomeDia = "inválido";
		}
		
		System.out.println(nomeDia);
				
		input.close();
	}
}