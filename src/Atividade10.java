import java.util.Scanner;
public class Atividade10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual a temperatura deseja converter?");
        int Celsius = leitor.nextInt();

        double Fahrenheit = (Celsius * 1.8 + 32);
        System.out.println("A Temperatura é de " + Fahrenheit + "ºF");
    }
}
