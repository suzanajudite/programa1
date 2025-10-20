//*Peça ao usuário que digite a sua cidade e verifique
// se ela começa com a letra "S" (ou outra letra de sua escolha).*//
import java.util.Locale;
import java.util.Scanner;

    public class q19 {
        public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
                System.out.print("Digite sua cidade: ");
                String cidade = sc.nextLine().trim();

                while (cidade.isEmpty()) {
                    System.out.print("Entrada vazia. Digite sua cidade: ");
                    cidade = sc.nextLine().trim();
                }

                boolean comecaComS = cidade.toUpperCase(Locale.ROOT).startsWith("S");

                if (comecaComS) {
                    System.out.println("Sua cidade começa com a letra S.");
                } else {
                    System.out.println("Sua cidade NÃO começa com a letra S.");
                }
            }
        }
    }

