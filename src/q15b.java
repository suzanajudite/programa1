//*Receba a altura e o peso de uma pessoa digitados pelo usuário.
// Em seguida, calcule o seu índice de massa corporal (IMC) utilizando
// a fórmula: IMC = peso / (altura * altura) e exiba o resultado.*//

import java.util.Locale;
import java.util.Scanner;

public class q15b {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double altura = lerDoublePositivo(sc, "Digite sua altura em metros (ex: 1,75 ou 1.75): ");
            double peso = lerDoublePositivo(sc, "Digite seu peso em kg (ex: 70,5 ou 70.5): ");

            double imc = peso / (altura * altura);

            // Impressão com formatação brasileira (vírgula como separador decimal)
            System.out.printf(new Locale("pt", "BR"), "IMC: %.2f%n", imc);
        }
    }

    private static double lerDoublePositivo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String linha = sc.nextLine().trim();

            // Permite vírgula ou ponto
            linha = linha.replace(',', '.');

            try {
                double valor = Double.parseDouble(linha);
                if (valor > 0) {
                    return valor;
                }
                System.out.println("Valor deve ser maior que zero. Tente novamente.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número válido.");
            }
        }
    }
}

