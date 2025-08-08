package tratamentoexcecao;

import java.util.Scanner;

public class Projeto_1 {

	public static void main(String[] args) {
		int a, b, c;
		Scanner leia = new Scanner(System.in);
		a = 10;
		System.out.print("Digite um número: ");
		b = leia.nextInt();

		try {
			c = a / b;
			System.out.print("Valor de C é: " + c);
		} catch (Exception erro) {
			System.out.print("Não existe divisão por 0");
		}

	}

}
