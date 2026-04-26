package atividadeCollections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class Questão_03CollectionSet {

	public static void main(String[] args) {
		
		// Entrada de Dados
		Set<Integer> numeros = new HashSet<>();
		Scanner leia = new Scanner(System.in);
		
		// Receber 10 números não repetidos
		while(numeros.size() <10) {
			System.out.println(" Digite 10 números não repetidos : ");
			int numero = leia.nextInt();
			
			numeros.add(numero);
        }

        // Saída de dados
        System.out.println("\nListar dados do Set:");

        Iterator<Integer> it = numeros.iterator();

        while (it.hasNext()) {
            Integer valor = it.next();
            System.out.println(valor);
        }

        leia.close();
			
		}
		
		

}


