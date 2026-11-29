package poo.heritage.vehicule;

public class Vehicule {
    private String nom;
    private double prix;

    public Vehicule(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public void emettreSon(){
        System.out.println("Le vehicule émet un son inconnu");
    }

    public void afficherInformations(){
        System.out.println(nom);
        System.out.println(prix);
        System.out.println(this);

    }
}
