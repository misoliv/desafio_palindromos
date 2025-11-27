package processar_palindromos;

import java.util.Scanner;

public class Palindromos {

    // Método separado para verificar palíndromo
    public static boolean ehPalindromo(String palavra) {
        if (palavra == null || palavra.isEmpty()) {
            return false;
        }

        String limpa = palavra.replaceAll("\\s+", "").toLowerCase();
        String invertida = new StringBuilder(limpa).reverse().toString();
        return limpa.equals(invertida);
    }

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);
        String palavra;

        System.out.println("=== VERIFICADOR DE PALÍNDROMOS ===");
        System.out.println("Digite uma palavra (ou 'sair' para encerrar):");

        while (true) {

            System.out.print("> ");
            palavra = leia.nextLine();

            if (palavra.equalsIgnoreCase("sair")) {
                System.out.println("Programa encerrado.");
                break;
            }

            if (palavra.trim().isEmpty()) {
                System.out.println("Por favor, digite uma palavra válida.");
                continue;
            }

            if (ehPalindromo(palavra)) {
                System.out.println("\"" + palavra + "\" é um palíndromo!\n");
            } else {
                System.out.println("\"" + palavra + "\" NÃO é um palíndromo.\n");
            }
        }

        leia.close();
    }
}


	//Teste realizado com as palavras Ana, Radar, Osso