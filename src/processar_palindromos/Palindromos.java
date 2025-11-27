package processar_palindromos;

import java.util.Scanner;

	public class Palindromos {

	    public static void main(String[] args) {

	        Scanner leia = new Scanner(System.in);

	        String palavra, limpa, invertida;

	        System.out.println("Digite uma palavra: ");
	        palavra = leia.nextLine();

	        limpa = palavra.replaceAll("\\s+", "").toLowerCase();

	        invertida = new StringBuilder(limpa).reverse().toString();

	        if (limpa.equals(invertida)) {
	            System.out.println("Resultado: É um palíndromo!");
	        } else {
	            System.out.println("Resultado: NÃO é um palíndromo!");
	        }

	        leia.close();
	    }
	}
