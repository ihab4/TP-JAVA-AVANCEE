package genericite.ecommerce;

import genericite.ecommerce.Utils.AffichageUtils;
import genericite.ecommerce.metier.Client;
import genericite.ecommerce.metier.Commande;
import genericite.ecommerce.metier.Produit;
import genericite.ecommerce.repositories.Repository;
import genericite.ecommerce.repositories.RepositoryMemoire;

import java.util.List;

public class Main {
    public static void main(String[] args){
        Repository<Produit> produits = new RepositoryMemoire<>();
        Repository<Client> clients = new RepositoryMemoire<>();
        Repository<Commande> commandes = new RepositoryMemoire<>();

        Produit p1 = new Produit(1, "dell", 2000);
        Produit p2 = new Produit(2, "hp", 23000);
        Produit p3 = new Produit(3, "lenovo", 10000);
        Produit p4 = new Produit(4, "mac", 15000);

        Client c1 = new Client(1, "ahmed", "ahmed@email.com");
        Client c2 = new Client(2, "mohamed", "mohamed@email.com");

        Commande cmd1 = new Commande(1, 200);
        Commande cmd2 = new Commande(2, 5000);


        produits.ajouter(p1);
        produits.ajouter(p2);
        produits.ajouter(p3);
        produits.ajouter(p4);

        produits.supprimer(4);

        clients.ajouter(c1);
        clients.ajouter(c2);

        commandes.ajouter(cmd1);
        commandes.ajouter(cmd2);

        AffichageUtils.afficherListe(produits.getAllElements());
        AffichageUtils.afficherListe(clients.getAllElements());
        AffichageUtils.afficherListe(commandes.getAllElements());

        /*
        List<Produit> tousProduits = produits.getAllElements();
        System.out.println(tousProduits);

        System.out.println(produits.rechercherParId(2));

         */


    }
}
