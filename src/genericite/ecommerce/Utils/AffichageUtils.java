package genericite.ecommerce.Utils;

import java.util.List;

public class AffichageUtils {

    public static <T> void afficherListe(List<T> liste){
        System.out.println(liste);
    }
}
