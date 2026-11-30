package poo.polymorphisme;

public abstract class Paiement {
    private double montant;
    private int numeroTransaction;

    public Paiement(double montant, int numeroTransaction) {
        this.montant = montant;
        this.numeroTransaction = numeroTransaction;
    }

    public abstract void effectuerPaiement(double montant);

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public int getNumeroTransaction() {
        return numeroTransaction;
    }

    public void setNumeroTransaction(int numeroTransaction) {
        this.numeroTransaction = numeroTransaction;
    }
}
