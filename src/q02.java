//Peça ao usuário que digite sua idade em texto (por exemplo, "18") e converta-a em um número inteiro.
    import java.util.Scanner;

    public class q02 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            // Solicita a idade em formato de texto
            System.out.print("Digite sua idade (em texto): ");
            String idadeTexto = entrada.nextLine();

            // Converte o texto para número inteiro
            try {
                int idade = Integer.parseInt(idadeTexto);
                System.out.println("Sua idade em número é: " + idade);
            } catch (NumberFormatException e) {
                System.out.println("Erro: o valor digitado não é um número inteiro válido!");
            }

            entrada.close();
        }
    }


