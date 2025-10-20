// 1. Solicite ao usuário seu nome e imprima uma mensagem de boas-vindas na tela.
import java.util.Scanner;

    public class q01 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);
            // Solicita o nome do usuário
            System.out.print("Digite seu nome: ");
            String nome = entrada.nextLine();

            // Exibe a mensagem de boas-vindas
            System.out.println("Seja bem-vindo(a), " + nome + "!");

            entrada.close();
        }
    }




