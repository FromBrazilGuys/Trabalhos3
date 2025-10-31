import java.util.Scanner;

public class Atividade3 {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o valor que quer converter:");
        double Real = leitor.nextDouble();

        double Dolar = 5.34;
        double Cambio = Real * Dolar;

        System.out.println("O valor é R$" + Cambio);
    }
}
