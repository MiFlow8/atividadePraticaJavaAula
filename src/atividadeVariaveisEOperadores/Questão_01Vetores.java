package atividadeVariaveisEOperadores;

import java.util.Scanner;

public class Questão_01Vetores {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		// Variaveis
		int vetorNumeros[] = { 2, 5, 1, 3, 4, 9, 7, 8, 10, 6 };
		int numero;
		int encontrou = 0;

		// Entrada de Dados
		System.out.println("Digite o número que você deseja encontrar: ");
		numero = leia.nextInt();

		// Processamento de Dados
		for (int i = 0; i < 10; i++) {
			if (vetorNumeros[i] == numero) {
				System.out.println("O número " + numero + " está localizado na posição : " + i);
				encontrou = 1;
				break;

			}
		}

		if (encontrou == 0) {
			System.out.println("O número " + numero + " não foi encontrado!");
		}

	}
}
