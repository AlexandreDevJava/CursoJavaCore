import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);

        System.out.println("Escolha a sua opção:");
        System.out.println("1. Ver fatura");
        System.out.println("2. Ver saldo");
        System.out.println("3. Emprestimo");
        System.out.println("4. Falar com atendente");

        int opcao;
        opcao = teclado.nextInt();

switch(opcao) {
    case 1:
        System.out.println("Sua fatura do é R$ 253.224,13");
        break;

    case 2:
        System.out.println("Seu saldo é: 2 conto");
        break;

    case 3:
        System.out.println("Redirecionando...");
        break;

    case 4:
        System.out.println("Redirecionando...");
        break;

    default:
        System.out.println("Nenhuma opçao selecionada");

}





    }
}