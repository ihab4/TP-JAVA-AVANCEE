package poo.polymorphisme;

public class CarteCredit extends Paiement{
    private int numeroCarte;

    public CarteCredit(double montant, int numeroTransaction, int numeroCarte) {
        super(montant, numeroTransaction);
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("paiement de " + montant +" effectué avec carte credit");
    }


}
