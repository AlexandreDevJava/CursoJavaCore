import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        //Comparação

        Scanner entrada = new Scanner (System.in);

        int n1;

        System.out.println("Digite o numero: ");
        n1 = entrada.nextInt();

        if(n1>0){System.out.println("Positivo");}
            if(n1<0){System.out.println("Negativo");}
                if(n1==0) {System.out.println("Zero");}


    }
}