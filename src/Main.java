import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null, "Ola, clicke em ok para começar");
        int idade = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite sua idade"));

        if (idade >= 18) {
            JOptionPane.showMessageDialog(null, "Seja bem vindo!");
        } else {
            JOptionPane.showMessageDialog(null, "idade insuficiente");
        }


    }
}