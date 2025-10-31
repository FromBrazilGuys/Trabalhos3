import java.util.Scanner;
public class Atividade12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite um número inteiro");
        int N1 = leitor.nextInt();

        System.out.println("Digite outro número inteiro");
        int N2 = leitor.nextInt();

        if (N1 > N2) {
            System.out.println("É maior de idade.");
            if (N2 > N1) {
                System.out.println("E também é idoso.");
            }
        } else {
            System.out.println("É menor de idade.");


        }
    }

}
