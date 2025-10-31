import java.util.Scanner;
public class Atividade5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = leitor.nextLine();

        System.out.println("Digite seu sobrenome:");
        String sobrenome = leitor.nextLine();

        System.out.println("Digite sua idade:");
        int idade = leitor.nextInt();

        char letra = nome.charAt(0);

        System.out.println("Olá, " + nome + " " + sobrenome + " de "
                + idade + " anos, com a inicial " + letra + " , Seja bem vindo");



    }
}
