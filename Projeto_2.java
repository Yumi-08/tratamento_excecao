package tratamentoexcecao;

import java.util.Scanner;

public class Projeto_2 {

	public static void main(String[] args) {
		int a, b;
		Scanner leia = new Scanner(System.in);

		System.out.print("Digite o primeiro número: ");
		a = leia.nextInt();

		System.out.print("Digite o primeiro número: ");
		b = leia.nextInt();

		System.out.println("Resultados");
		System.out.println("Soma" + (a + b));
		System.out.println("Subtração" + (a - b));
		System.out.println("Multiplicação" + (a * b));
		System.out.println("Divisão inteira" + (a % b));
		System.out.println("Divisão Exata" + ((double) a / b));
		leia.close();
	}

}
