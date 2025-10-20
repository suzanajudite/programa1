//*Solicite ao usuário que insira dois números decimais
// e calcule o resto da divisão entre eles.*//
import java.util.Scanner;

    public class q20 {
        private static double lerDouble(Scanner sc, String prompt) {
            while (true) {
                System.out.print(prompt);
                String entrada = sc.nextLine().trim();
                if (entrada.isEmpty()) {
                    System.out.println("Entrada vazia. Tente novamente.");
                    continue;
                }
                entrada = entrada.replace(',', '.'); // aceita vírgula como separador decimal
                try {
                    return Double.parseDouble(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("Número inválido. Tente novamente.");
                }
            }
        }

        public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
                double a = lerDouble(sc, "Digite o primeiro número decimal: ");
                double b = lerDouble(sc, "Digite o segundo número decimal (divisor): ");

                while (b == 0.0) {
                    System.out.println("O divisor não pode ser zero.");
                    b = lerDouble(sc, "Digite novamente o divisor (≠ 0): ");
                }

                double resto = a % b; // resto de double (mesma regra de sinal do dividendo)
                System.out.printf("Resto de %.10f %% %.10f = %.10f%n", a, b, resto);
            }
        }
    }

