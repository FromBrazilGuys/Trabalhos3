import java.util.Scanner;

public class Atividade16 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = leitor.nextInt();
        System.out.print("Qual seu tempo de contribuição: ");
        int contribuicao = leitor.nextInt();

        if (idade >= 65 || contribuicao >= 30) {
            System.out.println("Você pode se aposentar.");
        } else {
            System.out.println("Você ainda não pode se aposentar.");
        }

        leitor.close();
    }
}