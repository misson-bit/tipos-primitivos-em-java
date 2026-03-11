import java.util.Scanner;

public class NomeCompletos {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nomeCompleto = scanner.nextLine();
        String nomeNormalizado = nomeCompleto.trim().toUpperCase();

        System.out.println("Seu nome è: "+ nomeNormalizado);

    }
}
