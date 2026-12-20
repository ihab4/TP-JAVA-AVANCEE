package genericite.ecommerce.Utils;

import java.util.List;

public class AffichageUtils {

    public static <T> void afficherListe(List<T> liste){
        for (T e:liste){
            System.out.println(e);
        }
    }
}
