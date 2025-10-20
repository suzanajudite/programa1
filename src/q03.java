//Receba um número inteiro do usuário e converta-o em um número decimal (float).
    import java.util.Scanner;

    public class q03 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            // Solicita ao usuário um número inteiro
            System.out.print("Digite um número inteiro: ");
            int numeroInteiro = entrada.nextInt();

            // Converte o número inteiro em decimal (float)
            float numeroDecimal = (float) numeroInteiro;

            // Exibe o resultado da conversão
            System.out.println("O número em formato decimal é: " + numeroDecimal);

            entrada.close();
        }
    }


