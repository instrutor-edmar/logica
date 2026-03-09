// Fibonacci. Alguns números desta sequência são: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89...

import java.util.Scanner;

public class Exercicio31 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 

		//escreva seu código aqui
		
		 int n = input.nextInt();
		 int a = 0, b = 1, c;
		 if (n == 0) {
		 	System.out.println(a);
		 } else if (n == 1) {
		 	System.out.println(b);
		 } else {
		 	for (int i = 2; i <= n; i++) {
		 		c = a + b;
		 		a = b;
		 		b = c;
		 	}
		 	System.out.println(b);
		 }

		input.close();
	}
}