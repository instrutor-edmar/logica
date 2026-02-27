// Faça um programa que receba um valor que foi depositado e exiba o valor com rendimento após um mês. 
// Considere fixo o juro da poupança em 0.70% a. m.

import java.util.Scanner;

public class Exercicio7 {
	public static void main(String[] args) {
		 Scanner input = new Scanner(System.in); 
		 
		 double valorDepositado, rendimento;
		 
		 System.out.print("Digite o valor depositado: R$ ");
		 valorDepositado = input.nextDouble();
		 
		 rendimento = valorDepositado * 0.007;
		 
		 System.out.printf("Valor com rendimento: R$ %.2f%n", valorDepositado + rendimento);

		input.close();
	}
}