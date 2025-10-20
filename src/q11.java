// Receba uma string digitada pelo usuário e imprima o seu tamanho (número de caracteres)*/
import java.util.Scanner;

public class q11{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite uma string: ");
            String texto = sc.nextLine();

            if (texto == null || texto.isEmpty()) {
                System.out.println("Entrada vazia. Nada a contar.");
                return;
            }

            int lengthUtf16 = texto.length();
            int codePoints = texto.codePointCount(0, texto.length());

            System.out.println("length (UTF-16): " + lengthUtf16);
            System.out.println("codePointCount (Unicode): " + codePoints);
        }
    }
}
