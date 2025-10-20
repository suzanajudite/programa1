/*Solicite ao usuário uma sequência de números separados
por espaço e exiba quantos números foram digitados.*/

import java.util.Scanner;

    public class q08 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            // Solicita uma sequência de números
            System.out.print("Digite uma sequência de números separados por espaço: ");
            String numerosTexto = entrada.nextLine();

            // Divide a string em partes usando o espaço como separador
            String[] numeros = numerosTexto.trim().split("\\s+");

            // Conta quantos números foram digitados
            int quantidade = numeros.length;

            // Exibe o resultado
            System.out.println("Você digitou " + quantidade + " números.");

            entrada.close();
        }
    }


