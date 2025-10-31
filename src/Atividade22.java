import java.util.Scanner;

public class Atividade22 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("--- Cardápio ---");
        System.out.println("1 - Hambúrguer");
        System.out.println("2 - Pizza");
        System.out.println("3 - Sopa");
        System.out.println("4 - Taco");
        System.out.println("5 - Sushi");
        System.out.print("Escolha uma opção: ");
        int opcao = leitor.nextInt();

        switch (opcao) {
            case 1: System.out.println("Você escolheu Hambúrguer."); break;
            case 2: System.out.println("Você escolheu Pizza."); break;
            case 3: System.out.println("Você escolheu Sopa."); break;
            case 4: System.out.println("Você escolheu Taco."); break;
            case 5: System.out.println("Você escolheu Sushi."); break;
            default: System.out.println("Opção inválida."); break;
        }

        leitor.close();
    }
}
