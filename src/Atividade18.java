import java.util.Scanner;

public class Atividade18 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("O cliente é VIP? (1 para SIM, 0 para NÃO): ");
        int eVip = leitor.nextInt();
        System.out.print("Qual o valor da compra? R$ ");
        double valorCompra = leitor.nextDouble();

        if (eVip == 1 || valorCompra > 500.00) {
            System.out.println("Desconto aplicado");
        } else {
            System.out.println("Sem desconto.");
        }

        leitor.close();
    }
}