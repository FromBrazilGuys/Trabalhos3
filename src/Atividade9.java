import java.util.Scanner;
public class Atividade9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual o valor total da conta?");
        int conta = leitor.nextInt();

        System.out.println("Quando de gorjeta em % deseja?");
        int gorjeta = leitor.nextInt();

        int G = (conta * gorjeta) / 100;
        System.out.println("O valor da gorgeta é de R$" + G);
    }
}
