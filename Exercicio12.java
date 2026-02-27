// Faça um programa que receba um número inteiro entre 1 e 12 e informe o mês correspondente (1 = janeiro, 2 = fevereiro),

import java.util.Scanner;

public class Exercicio12 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 

		int mes;
		String nomeMes;
		
		System.out.print("Digite um número entre 1 e 12: ");
		mes = input.nextInt();
		
		switch (mes) {
			case 1:
				nomeMes = "janeiro";
				break;
			case 2:
				nomeMes = "fevereiro";
				break;
			case 3:
				nomeMes = "março";
				break;
			case 4:
				nomeMes = "abril";
				break;
			case 5:
				nomeMes = "maio";
				break;
			case 6:
				nomeMes = "junho";
				break;
			case 7:
				nomeMes = "julho";
				break;
			case 8:
				nomeMes = "agosto";
				break;
			case 9:
				nomeMes = "setembro";
				break;
			case 10:
				nomeMes = "outubro";
				break;
			case 11:
				nomeMes = "novembro";
				break;
			case 12:
				nomeMes = "dezembro";
				break;
			default:
				nomeMes = "inválido";
		}
		
		System.out.println(nomeMes);
		
		input.close();
	}
}