//Solicite ao usuário um número inteiro e exiba se ele é par ou ímpar//
import java.util.Scanner;

    public class q12 {
        public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
                System.out.print("Digite um número inteiro: ");
                int n = sc.nextInt();

                String resultado = (n % 2 == 0) ? "par" : "ímpar";
                System.out.println(n + " é " + resultado + ".");
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro válido.");
            }
        }
    }

