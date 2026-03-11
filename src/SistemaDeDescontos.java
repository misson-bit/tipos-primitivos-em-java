import java.util.Scanner;

public class SistemaDeDescontos {
    public static void main (String[] args ){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual foi o valor da sua compra?");
        double compra = scanner.nextDouble();

        System.out.println("Você é assossiado? (S/N)");
        String assosiado = scanner.next();


        if (assosiado.equals("S")||(compra >= 500.00)){
            System.out.println("Você é nosso associado.");
            double desconto = compra * 0.80;
            System.out.println("Voê recebeu 20% de desconto");
            System.out.println("Sua compra ficou no valor de: R$ "+ desconto);
        }
        else if ((compra >= 200.00) && (compra <= 499.99)) {
            double desconto = compra * 0.90;
            System.out.println("Você recebeu 10% de desconto");
            System.out.println("Sua compra ficou no valor de: R$ " + desconto);
        }
        else {
            System.out.println("Você não teve desconto nessa compra.");
        }

    }
}
