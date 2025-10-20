//*Receba a altura e o peso de uma pessoa digitados pelo usuário.
// Em seguida, calcule o seu índice de massa corporal (IMC) utilizando
// a fórmula: IMC = peso / (altura * altura) e exiba o resultado.*//

import java.util.Scanner;

public class q15 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite sua altura em metros (ex: 1.75): ");
            double altura = sc.nextDouble();

            System.out.print("Digite seu peso em kg (ex: 70.5): ");
            double peso = sc.nextDouble();

            double imc = peso / (altura * altura);
            System.out.printf("IMC: %.2f%n", imc);
        }
    }
}