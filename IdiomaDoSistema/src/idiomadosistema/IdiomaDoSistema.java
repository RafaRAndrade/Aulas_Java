package idiomadosistema;

import java.util.Locale;

/**
 *
 * @author rafaelarodriguesdeandrade
 */
public class IdiomaDoSistema {
    public static void main(String[] args) {
       Locale localidade = Locale.getDefault();
        System.out.println("Idioma: " + localidade.getLanguage());
    }
    
}
