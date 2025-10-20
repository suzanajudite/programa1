/*Receba um número inteiro digitado pelo usuário e verifique se ele é positivo ou negativo.*/
import java.util.Scanner;

public class q13 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite um número inteiro: ");
            int n = sc.nextInt();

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