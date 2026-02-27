/* Faça um programa que receba o salário de um funcionário chamado Carlos. Sabe-se que outro funcionário, João, tem salário equivalente a um terço do salário de Carlos. 
 * Carlos aplicará seu salário integralmente na caderneta de poupança, que rende 2% ao mês, e João aplicará seu salário integralmente no fundo de renda fixa, que rende 5% ao mês. 
 * O programa deverá calcular e mostrar a quantidade de meses necessários para que o valor pertencente a João iguale ou ultrapasse o valor pertencente a Carlos. */

import java.util.Scanner;

public class Exercicio16 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 

		double salarioCarlos, salarioJoao, montanteCarlos, montanteJoao;
		int meses = 0;
		
		System.out.print("Digite o salário de Carlos: R$ ");
		salarioCarlos = input.nextDouble();
		salarioJoao = salarioCarlos / 3;
		
		montanteCarlos = salarioCarlos;
		montanteJoao = salarioJoao;
		
		while (montanteJoao < montanteCarlos) {
			montanteCarlos *= 1.02; // 2% ao mês
			montanteJoao *= 1.05;   // 5% ao mês
			meses++;
		}
		
		System.out.println("Meses necessários: " + meses);
		System.out.printf("Montante de Carlos: R$ %.2f%n", montanteCarlos);
		System.out.printf("Montante de João: R$ %.2f%n", montanteJoao);
		
		input.close();
	}
}