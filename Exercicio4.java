// Escrever um programa que leia o nome de um aluno e as notas das três provas que ele obteve no semestre. 
// No final informar o nome do aluno e a sua média (aritmética).

import java.util.Scanner;

public class Exercicio4 {
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		
		 //escreva seu código aqui
		 String nome = input.nextLine();
		 double nota1 = input.nextDouble();
		 double nota2 = input.nextDouble();
		 double nota3 = input.nextDouble();
		 double media = (nota1 + nota2 + nota3) / 3;
		 System.out.println(nome + " " + media);
		 
		
		input.close();
	}
}
