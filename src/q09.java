/* Receba o nome de um animal digitado pelo usuário e exiba uma mensagem informando
qual animal foi digitado.*/

import javax.swing.JOptionPane;

    public class q09 {
        public static void main(String[] args) {
            String animal = JOptionPane.showInputDialog(
                    null,
                    "Digite o nome de um animal:",
                    "Entrada",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (animal == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "Operação cancelada."
                );
            } else if (animal.trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Você não digitou o nome de um animal."
                );
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Você digitou: " + animal.trim()
                );
            }
        }
    }

