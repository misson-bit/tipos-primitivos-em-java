public class TrabalhandocomStrings {
    public static void main(String[] args) {

        String nome = "Gabriel";
        String nome2 = "Jefersson";
        String sobrenome = " Misson";

       int tamanhoNome = nome.length();
       boolean saoIguais = nome.equals(nome2);
       String nomeCompleto = nome.concat(sobrenome);


        System.out.println("Olá, " + nome.toUpperCase() + "! " + "Seu nome tem " + tamanhoNome + " caracteres");
        System.out.println("Os nomes são iguais? " + saoIguais);
        System.out.println("Nome completo: " + nomeCompleto);

    }
}
