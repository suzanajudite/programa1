
import java.util.Scanner;

    public class q06 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            // Solicita o ano de nascimento do usuário
            System.out.print("Digite o seu ano de nascimento: ");
            int anoNascimento = entrada.nextInt();

            // Define o ano de referência
            int anoReferencia = 2025;

            // Calcula a idade em 2025
            int idade = anoReferencia - anoNascimento;

            // Exibe o resultado
            System.out.println("Em " + anoReferencia + " você terá " + idade + " anos de idade.");

            entrada.close();
        }
    }



