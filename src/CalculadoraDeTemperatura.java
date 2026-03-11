import java.util.Scanner;

public class CalculadoraDeTemperatura {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        double temperaturaFahrenheit;
        double temperaturaCelsius;

//        System.out.println("Digite a temperatura em Fahrenheit: ");
//        temperaturaFahrenheit = scanner.nextDouble();
//
//        temperaturaCelsius = ((temperaturaFahrenheit - 32) * 5)/9.0;
//
//        System.out.printf("A temperatura em Graus é: %.2fC°", temperaturaCelsius);

        System.out.println("Digite a temperatura em graus Celsius: ");
        temperaturaCelsius = scanner.nextDouble();

//Como no anterior era de Fahrenhit para celsius a conversão pedia que o 5 fosse antes. Nessa o 9 deve vir antes para que de certo, e a soma depois.
        temperaturaFahrenheit =(temperaturaCelsius * 9.0/5) +32;

        System.out.printf("A temperatura é: %.2f ",temperaturaFahrenheit);


    }


}
