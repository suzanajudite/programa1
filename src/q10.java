/**Peça ao usuário que digite o seu nome e o seu sobrenome. Em seguida, exiba
 o nome completo invertido (sobrenome, nome). */
import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite seu nome: ");
            String nome = sc.nextLine();

            System.out.print("Digite seu sobrenome: ");
            String sobrenome = sc.nextLine();

            if (isBlank(nome) || isBlank(sobrenome)) {
                System.out.println("Nome e sobrenome são obrigatórios.");
                return;
            }

            nome = nome.trim();
            sobrenome = sobrenome.trim();

            System.out.println("Nome invertido: " + sobrenome + ", " + nome);
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
