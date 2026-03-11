import java.util.Locale;

public class IdiomaDoSistema {
    public static void main (String[] args){
        Locale sistema = Locale.getDefault();
        String idioma = sistema.getDisplayLanguage().toUpperCase();
        String codigo = sistema.getLanguage().toUpperCase();
        String pais = sistema.getDisplayCountry().toUpperCase();

        System.out.println("O idioma do seu sistema é: " + idioma);
        System.out.println("O código do seu sistema é: " + codigo);
        System.out.println("Você está no: " + pais);


    }
}
