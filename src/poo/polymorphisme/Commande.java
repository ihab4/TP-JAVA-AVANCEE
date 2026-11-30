package poo.polymorphisme;

public class Commande {
    //private double montant;
    private Paiement moyenPaiement;

    public Commande(/*double montant,*/ Paiement moyenPaiement) {
        //this.montant = montant;
        this.moyenPaiement = moyenPaiement;
    }

    public void traiterPaiement(){
        moyenPaiement.effectuerPaiement(moyenPaiement.getMontant());
    }
}
