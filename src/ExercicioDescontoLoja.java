import java.util.Scanner;

public class ExercicioDescontoLoja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da sua compra R$ ");
        double valorDaCompra = scanner.nextDouble();
//        Aqui peço ao usuário digitar quanto ele gastou na loja.

        System.out.println("Você é Cliente Premium? (true/false): ");
        boolean clientePremium = scanner.nextBoolean();
//        Aqui o mesmo informa se é premium ou não.

        double valorFinal = valorDaCompra;
//        Aqui é onde o valor fica evidente para leitura e aplicação de descontos.

        if (valorDaCompra >= 200){
//            Fiz um SE onde se for maior ou igual á 200R$
            if (clientePremium) {
                valorFinal = valorDaCompra - (valorDaCompra * 0.15);
            } else {
                valorFinal = valorDaCompra - (valorDaCompra *0.05);

            }
        }

        System.out.println("Valor total a ser pago é de R$: " + valorFinal);

    }
}
