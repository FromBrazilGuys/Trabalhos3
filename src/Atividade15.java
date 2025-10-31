import java.util.Scanner;

public class Atividade15 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite seu peso: ");
        double peso = leitor.nextDouble();
        System.out.print("Digite sua altura: ");
        double altura = leitor.nextDouble();

        double imc = peso / (altura * altura);
        System.out.println("Seu IMC é: " + imc);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso.");
        } else if (imc < 25) {
            System.out.println("Peso ideal.");
        } else {
            System.out.println("Acima do peso.");
        }

        leitor.close();
    }
}