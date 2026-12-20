package genericite.ecommerce.repositories;

import genericite.ecommerce.metier.Entite;

import java.util.List;

public interface Repository <T>{
    void ajouter(T element);
    void supprimer(int id);
    T rechercherParId(int id);
    List<T> getAllELements();
}
