import java.util.Scanner;
/*Receba um número inteiro digitado pelo usuário e verifique se ele é positivo ou negativo.*/
public class q13b {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Integer n = null;

            while (n == null) {
                System.out.print("Digite um número inteiro: ");
                if (sc.hasNextInt()) {
                    n = sc.nextInt();
                } else {
                    System.out.println("Entrada inválida. Tente novamente.");
                    sc.next(); // consome o token inválido
                }
            }

            if (n > 0) {
                System.out.println(n + " é positivo.");
            } else if (n < 0) {
                System.out.println(n + " é negativo.");
            } else {
                System.out.println("Zero não é positivo nem negativo.");
            }
        }
    }
}