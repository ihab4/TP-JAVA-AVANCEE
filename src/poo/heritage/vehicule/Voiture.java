package poo.heritage.vehicule;

public class Voiture extends Vehicule {
    private String modele;
    private int annee;

    public Voiture(String nom, double prix, String modele, int annee) {
        super(nom, prix);
        this.modele = modele;
        this.annee = annee;
    }

    public void emettreSon(){
        System.out.println("La voiture Vrombit");
    }

    @Override
    public String toString() {
        return "Voiture{" +
                "modele='" + modele + '\'' +
                ", annee=" + annee +
                '}';
    }
}
