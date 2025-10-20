/*  Peça ao usuário que insira dois números e exiba o maior deles. */
import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite o primeiro número: ");
            double a = sc.nextDouble();

            System.out.print("Digite o segundo número: ");
            double b = sc.nextDouble();

            double maior = (a > b) ? a : b;
            System.out.println("Maior: " + maior);
        }
    }
}

