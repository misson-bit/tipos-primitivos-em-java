public class ExerciciosDeIfElseIfElse {
    public static void main(String[] args) {
//        int idade = 30;
//
//        if (idade >= 18){
//            System.out.println("Você é maior de idade");
//        }
//        else {
//            System.out.println("Você é menor de  idade!");
//        }
//        boolean estaChovendo = true;
//        if (! estaChovendo){
//            System.out.println("Vamos sair para passer!");
//        }
//        else {
//            System.out.println("Vamos ficar em casa.");
//        }
        boolean temDinheiro = false;
        boolean temCartao = false;
        if (temDinheiro && temCartao){
            System.out.println("Pede um Ifood, e um Zé Delivery");
        }
        else if (temCartao || temCartao){
            System.out.println("Pede um Ifood");
        }
        else {
            System.out.println("Deixa para a próxima.");
        }

        String mensagem = (temDinheiro) ? "Pede um Ifood!" : "Come o que tem na geladeira.";
        System.out.println(mensagem);
    }

}
