import java.util.Scanner;

public class TextosExercicios {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);



        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Digite seu peso(ex: 78.6):  ");
        double peso = scanner.nextDouble();
        System.out.println("Quantos anos você tem? ");
        int idade = scanner.nextInt();

        System.out.println("Seu nome é: " + nome);
        System.out.println("Sua idade é: " + idade);
        System.out.println("Seu peso é: " + peso);





    }
}
