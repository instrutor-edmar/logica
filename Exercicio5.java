// Ler uma temperatura em graus Celsius e apresentá-la convertida em graus Fahrenheit. 
// A fórmula de conversão é:  F= (9*C+160) / 5,  sendo F a temperatura em Fahrenheit e C a temperatura em Celsius. 

import java.util.Scanner; 

public class Exercicio5 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		double celsius, fahrenheit;
		
		System.out.print("Digite a temperatura em Celsius: ");
		celsius = input.nextDouble();
		
		fahrenheit = (9 * celsius + 160) / 5;
		
		System.out.printf("Temperatura em Fahrenheit: %.2f°F%n", fahrenheit);
		 
		 input.close();
	}
}
