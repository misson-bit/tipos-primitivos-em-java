import java.util.Scanner;

public class RelatorioDeLaboratorio {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Relatorio Diario Do Laboratorio");


//        Aqui começo pedindo ao colaborador que escreva quantas amostras ele colheu no dia
        System.out.println("Quantas amostras você coletou hoje?");
        int amostras = scanner.nextInt();
        int totalAmostras = amostras;

        while (totalAmostras<=0){
            System.out.println("O número digitado não pode ser igual a zero. Digite novamente:");
            totalAmostras = scanner.nextInt();
        }

//        Aqui peço o tempo que levou para concluir as coletas
        System.out.println("Quanto tempo levou para fazer as coletas? (Em minutos)");
        double tempo = scanner.nextDouble();
        double tempoTotalMin = tempo;

//        Aqui o mesmo escreve quantas foram aproveitadas
        System.out.println("Quantas amostras são válidas?");
        int validas = scanner.nextInt();
        int totalValidas = validas;

//        Aqui farei os cálculos para chegar no resultado
        double tempoMedioDeColeta = tempoTotalMin / totalAmostras;
        double percentualValidos = (totalValidas / (double) totalAmostras) * 100.0;

//        Aqui imprimo o relatório total do que foi feito no dia
        System.out.println("Relatorio Diario Do Laboratorio");
        System.out.println("Foram coletadas: "+ totalAmostras);
        System.out.printf("O tempo total foi de: %.2f\n",tempoTotalMin);
        System.out.println("Tem um total amostras válidas de: "+totalValidas);
        System.out.printf("O tempo médio de coleta foi: %.2f\n",tempoMedioDeColeta);
        System.out.printf("O percentual de aproveitamneto foi de: %.2f\n", percentualValidos);


    }

}
