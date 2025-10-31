import java.util.Scanner;
public class Atividade8 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite a sua idade");
        int idade = leitor.nextInt();
        int Idadedias = idade * 365;
        int Idademeses = idade * 12;
        System.out.println("A sua idade é de: " + idade + " anos ou " + Idademeses + " meses, ou " + Idadedias + " dias");


    }
}
