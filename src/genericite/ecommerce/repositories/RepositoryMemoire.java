package genericite.ecommerce.repositories;

import genericite.ecommerce.metier.Entite;

import java.util.ArrayList;
import java.util.List;

public class RepositoryMemoire <T extends Entite> implements Repository <T> {
    ArrayList<T> elements = new ArrayList<>();

    @Override
    public void ajouter(T element){
        elements.add(element);
    }

    @Override
    public void supprimer(int id){
        for (T e:elements){
            if(e.getId()==id){
                elements.remove(e);
            }
        }
    }

    @Override
    public T rechercherParId(int id){
        for (T e: elements){
            if(e.getId()==id){
                return e;
            }
        }
        return null;
    }

    @Override
    public List<T> getAllELements() {
        return elements.stream().toList();
    }
}
