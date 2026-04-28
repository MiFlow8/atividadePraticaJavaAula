package estruturaDeDados;

import java.util.Scanner;
import java.util.Stack;

public class CollectionStack_Pilha {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		Stack<String> pilha = new Stack<>();

		int opcao;

		do {
			System.out.println("\nDigite uma opção:");
			opcao = leia.nextInt();
			leia.nextLine();

			switch (opcao) {

			case 1:
				System.out.println("Digite o nome:");
				String livro = leia.nextLine();

				pilha.push(livro);

				System.out.println("\nPilha:");
				for (String l : pilha) {
					System.out.println(l);
				}

				System.out.println("Livro adicionado!");
				break;

			case 2:
				System.out.println("\nLista de Livros na Pilha:");
				for (String l : pilha) {
					System.out.println(l);
				}
				break;

			case 3:
				if (pilha.isEmpty()) {
					System.out.println("\nA Pilha está vazia!");
				} else {
					pilha.pop();

					System.out.println("\nPilha:");
					for (String l : pilha) {
						System.out.println(l);
					}

					System.out.println("Um Livro foi retirado da pilha!");
				}
				break;

			case 0:
				System.out.println("\nPrograma Finalizado!");
				break;

			default:
				System.out.println("\nOpção inválida!");
			}

		} while (opcao != 0);

		leia.close();

	}

}
