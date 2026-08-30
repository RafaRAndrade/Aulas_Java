package resolucaodatela;
import java.awt.Dimension;
import java.awt.Toolkit;
public class ResolucaoDaTela {
    public static void main(String[] args) {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension dimensao = toolkit.getScreenSize();
        
        int largura = dimensao.width;
        int altura = dimensao.height;
        
        System.out.println("Largura: " + largura);
        System.out.println("Altura: " + altura);
    }
    
}
