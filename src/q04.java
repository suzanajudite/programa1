//Peça ao usuário para digitar dois números inteiros e exiba a soma deles.
    import java.util.Scanner;

    public class q04 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            // Solicita os dois números inteiros
            System.out.print("Digite o primeiro número inteiro: ");
            int numero1 = entrada.nextInt();

            System.out.print("Digite o segundo número inteiro: ");
            int numero2 = entrada.nextInt();

            // Calcula a soma
            int soma = numero1 + numero2;

            // Exibe o resultado
            System.out.println("A soma dos dois números é: " + soma);

            entrada.close();
        }
    }


