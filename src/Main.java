import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        int nota = Integer.parseInt(JOptionPane.showInputDialog("Digite a nota do aluno:"));

        if(nota == 7)
        {JOptionPane.showMessageDialog(null, "Aluno aprovado!");}

        else if (nota == 8)
        {JOptionPane.showMessageDialog(null, "Aluno aprovado com boa nota!");}

        else if (nota == 9)
        {JOptionPane.showMessageDialog(null, "Aluno aprovado com otima nota!");}

        else if (nota == 10)
        {JOptionPane.showMessageDialog(null, "Aluno aprovado com exelencia!");}

        else{JOptionPane.showMessageDialog(null, "Aluno Reprovado ;-;");}


    }
}