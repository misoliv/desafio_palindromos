package processar_palindromos;

import java.util.Scanner;

public class Palindromos {

    // Método para verificar se é palíndromo
    public static boolean ehPalindromo(String entrada) {

        if (entrada == null) {
            return false;
        }

        // Remove espaços e deixa tudo minúsculo
        String limpa = entrada.replaceAll("\\s+", "").toLowerCase();

        if (limpa.isEmpty()) {
            return false;
        }

        String invertida = new StringBuilder(limpa).reverse().toString();

        return limpa.equals(invertida);
    }

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);
        String entrada;

        System.out.println("=== TESTADOR DE PALÍNDROMOS ===");
        System.out.println("Digite uma palavra, número ou frase.");
        System.out.println("Digite 'sair' para encerrar.\n");

        while (true) {

            System.out.print("> ");
            entrada = leia.nextLine();

            if (entrada.equalsIgnoreCase("sair")) {
                System.out.println("Programa encerrado.");
                break;
            }

            if (entrada.trim().isEmpty()) {
                System.out.println("Digite algo válido!\n");
                continue;
            }

            if (ehPalindromo(entrada)) {
                System.out.println("\"" + entrada + "\" É um palíndromo!\n");
            } else {
                System.out.println("\"" + entrada + "\" NÃO é um palíndromo.\n");
            }
        }

        leia.close();
    }
}

