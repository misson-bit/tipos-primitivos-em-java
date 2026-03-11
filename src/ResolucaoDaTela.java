import java.awt.*;

public class ResolucaoDaTela {
    public static void main (String[] args){
        Toolkit sistema = Toolkit.getDefaultToolkit();
        Dimension tamanhoTela =sistema.getScreenSize();
        int altura = tamanhoTela.height;
        int largura = tamanhoTela.width;


            System.out.println("A resolução da sua tela principal é: "+ largura + " X " +altura+" pixels");

        System.out.println("-----------------------------------------------------");

        GraphicsEnvironment sistema1 = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] telas = sistema1.getScreenDevices();
        System.out.println("Você possui: "+ telas.length + " Telas");

        for (int i =0; i < telas.length; i++) {
            DisplayMode modo = telas[i].getDisplayMode();
            int altura1 = modo.getHeight();
            int largura1 = modo.getWidth();
            System.out.println("Monitor "+(i+1)+": "+largura1+ " X "+altura1);
        }



    }
}
