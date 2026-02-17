import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        //Media

        Scanner entrada = new Scanner(System.in);

        System.out.print("Nota 1° Bimestre: ");
        double nota1= entrada.nextDouble();
        System.out.print("Nota 2° Bimestre: ");
        double nota2 = entrada.nextDouble();
        System.out.print("Nota 3° Bimestre: ");
        double nota3 = entrada.nextDouble();
        System.out.print("Nota 4° Bimestre: ");
        double nota4 = entrada.nextDouble();


        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        System.out.println("Média: " + media);

        if (media >= 7){System.out.print("Aprovado");}
        else{System.out.print("Reprovado");}


    }
}