//Receba um número decimal do usuário e calcule o seu quadrado.
    import java.util.Scanner;

    public class q05 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            // Solicita um número decimal
            System.out.print("Digite um número decimal: ");
            double numero = entrada.nextDouble();

            // Calcula o quadrado do número
            double quadrado = numero * numero;

            // Exibe o resultado
            System.out.println("O quadrado de " + numero + " é: " + quadrado);

            entrada.close();
        }
    }



