package genericite.ecommerce.repositories;

import genericite.ecommerce.metier.Client;
import genericite.ecommerce.metier.Entite;

import java.util.ArrayList;
import java.util.List;

public class RepositoryMemoire <T extends Entite>{
    List<T> maCollection;
    ArrayList<T> elements;

    public void ajouter(T element){
        elements.add(element);
    }

    /*
    public Entite rechercherParId(int id){
        return elements.get()
    }

     */

    /*
    public T supprimer(int id){
        return new Entite(1);
    }

     */

    /*
    public List<T> trouverTous(){
        rechercherParId()
    }

     */


}
