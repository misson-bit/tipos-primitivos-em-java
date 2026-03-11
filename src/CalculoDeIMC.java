import java.util.Scanner;

public class CalculoDeIMC {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);


        System.out.println("Digite seu peso: (ex: 85,6) ");
        double peso =scanner.nextDouble();
        System.out.println("Digite sua Altura: ");
        double altura = scanner.nextDouble();
        double IMC = peso / (altura * altura);
        System.out.printf("Seu IMC é: %.2f", IMC);

    }
}
