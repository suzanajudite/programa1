//*Receba a base e a altura de um retângulo digitados pelo usuário.
// Em seguida, calcule a sua área e exiba o resultado.*//
import java.util.Locale;
import java.util.Scanner;

    public class q18 {
        public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
                // Ajuste a localidade conforme o separador decimal desejado:
                // US -> ponto (.)
                // pt-BR -> vírgula (,)
                sc.useLocale(Locale.US);

                System.out.print("Informe a base do retângulo: ");
                double base = sc.nextDouble();

                System.out.print("Informe a altura do retângulo: ");
                double altura = sc.nextDouble();

                double area = base * altura;

                // Exibição com 2 casas decimais (aqui usando Locale.US)
                System.out.printf(Locale.US, "Área do retângulo: %.2f%n", area);
            }
        }
    }

