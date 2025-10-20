/*Peça ao usuário que digite seu primeiro nome e seu sobrenome separadamente.
 Em seguida, concatene-os em uma única string e exiba o nome completo.*/
import java.util.Scanner;


    public class q07{
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            // Solicita o primeiro nome
            System.out.print("Digite seu primeiro nome: ");
            String primeiroNome = entrada.nextLine();

            // Solicita o sobrenome
            System.out.print("Digite seu sobrenome: ");
            String sobrenome = entrada.nextLine();

            // Concatena os dois nomes em uma única string
            String nomeCompleto = primeiroNome + " " + sobrenome;

            // Exibe o nome completo
            System.out.println("Seu nome completo é: " + nomeCompleto);

            entrada.close();
        }
    }



