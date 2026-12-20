package genericite.ecommerce;

import genericite.ecommerce.metier.Client;
import genericite.ecommerce.metier.Commande;
import genericite.ecommerce.metier.Produit;
import genericite.ecommerce.repositories.RepositoryMemoire;

import java.rmi.server.RMIClientSocketFactory;

public class Main {
    public static void main(String[] args){
        RepositoryMemoire<Produit> produits = new RepositoryMemoire<>();
        RepositoryMemoire<Client> clients = new RepositoryMemoire<>();
        RepositoryMemoire<Commande> commandes = new RepositoryMemoire<>();

        Produit p1 = new Produit(1, "dell", 2000);
        Produit p2 = new Produit(2, "hp", 23000);
        Produit p3 = new Produit(3, "lenovo", 10000);
        Produit p4 = new Produit(4, "mac", 15000);


        produits.ajouter(p1);
        produits.ajouter(p2);
        produits.ajouter(p3);
        produits.ajouter(p4);

        produits.supprimer(4);

        //produits.getAllElements();

        System.out.println(produits.rechercherParId(2));


    }
}
