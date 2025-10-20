//*Solicite ao usuário que insira o seu estado civil
// e exiba uma mensagem apropriada (por exemplo:
// "Você é casado(a)", "Você é solteiro(a)", etc.).*//

import java.util.Scanner;

    public class q17 {
        public static void main(String[] args) {
            try (Scanner sc = new Scanner(System.in)) {
                System.out.println("Informe seu estado civil:");
                System.out.println("1 - Solteiro(a)");
                System.out.println("2 - Casado(a)");
                System.out.println("3 - Divorciado(a)");
                System.out.println("4 - Viúvo(a)");
                System.out.println("5 - Separado(a)");
                System.out.println("6 - União estável");
                System.out.print("Opção: ");

                int opcao = sc.nextInt();

                String msg;
                switch (opcao) {
                    case 1 -> msg = "Você é solteiro(a).";
                    case 2 -> msg = "Você é casado(a).";
                    case 3 -> msg = "Você é divorciado(a).";
                    case 4 -> msg = "Você é viúvo(a).";
                    case 5 -> msg = "Você é separado(a).";
                    case 6 -> msg = "Você está em união estável.";
                    default -> msg = "Opção inválida.";
                }

                System.out.println(msg);
            }
        }
    }

