public class OperadoresAritmeticos {

    public static void main(String[] args) {
        double pao = 10.50;
        double queijo = 7.00;
        double acucar = 1.00;
        double desconto = 5.00;
        int totalDiasMes = 30;

        double valorTotal = pao + queijo + acucar;
        double valorTotalComDesconto = valorTotal - desconto;
        double valorTotalDividido = valorTotal / 2;
        double valorTotalMensal = valorTotalComDesconto * totalDiasMes;

        System.out.printf("Valor Total = " + valorTotal);
        System.out.printf("Valor Total com Desconto = " + valorTotalComDesconto);
        System.out.printf("Valor Total dividivo = " + valorTotalDividido);
        System.out.printf("Valot gasto mensalmente = " + valorTotalMensal);
    }
}
