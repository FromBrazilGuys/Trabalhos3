import java.util.Scanner;
public class Ativiade5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = leitor.nextLine();

        System.out.println("Digite seu sobrenome:");
        String sobrenome = leitor.nextLine();

        System.out.println("Digite sua idade:");
        int idade = leitor.nextInt();

        System.out.println("Digite a primeira letra do seu nome:");
        String Letra = leitor.nextLine();

            System.out.println("Olá, " + nome + " " + sobrenome + " de " + idade + " anos, com a inicial "
                + Letra + " , Seja bem vindo");



    }
}
