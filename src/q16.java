/* Peça ao usuário que digite o seu nome e verifique se ele contém mais de 5 caracteres.*/
import java.util.Scanner;

    public class q16 {
        public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
                System.out.print("Digite seu nome: ");
                String nome = sc.nextLine();

                // Remove espaços no início/fim para evitar inflar o tamanho
                String nomeTrim = nome.trim();
                int tamanho = nomeTrim.length();

                if (tamanho == 0) {
                    System.out.println("Nome vazio. Tente novamente.");
                    return;
                }

                if (tamanho > 5) {
                    System.out.println("Seu nome tem mais de 5 caracteres.");
                } else {
                    System.out.println("Seu nome NÃO tem mais de 5 caracteres.");
                }
            }
        }
    }

