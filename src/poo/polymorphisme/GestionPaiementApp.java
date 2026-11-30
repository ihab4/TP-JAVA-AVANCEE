package poo.polymorphisme;

public class GestionPaiementApp {
    static void main() {
        Paiement paiementCarte = new CarteCredit(500, 001, 1234567989);
        Paiement paiementPaypal = new Paypal(900, 002, "jon@snow.com");

        Commande commande1 = new Commande(paiementCarte.getMontant(), paiementCarte);
        commande1.traiterPaiement();

        Commande commande2 = new Commande(paiementPaypal.getMontant(), paiementPaypal);
        commande2.traiterPaiement();
    }
}
