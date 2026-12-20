package genericite.ecommerce;

import genericite.ecommerce.metier.Client;
import genericite.ecommerce.metier.Commande;
import genericite.ecommerce.metier.Produit;
import genericite.ecommerce.repositories.RepositoryMemoire;

public class Main {
    public static void main(String[] args){
        RepositoryMemoire<Produit> produits = new RepositoryMemoire<>();
        RepositoryMemoire<Client> clients = new RepositoryMemoire<>();
        RepositoryMemoire<Commande> commandes = new RepositoryMemoire<>();


    }
}
