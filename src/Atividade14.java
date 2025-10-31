import java.util.Scanner;

public class Atividade14 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int senhaCorreta = 7697;

        System.out.print("Digite sua senha: ");
        int senhaDigitada = leitor.nextInt();

        if (senhaDigitada == senhaCorreta) {
            System.out.println("Acesso liberado.");
        } else {
            System.out.println("Acesso negado.");
        }

        leitor.close();
    }
}