package poo.interfaces.empruntable;

public class Utilisateur {
    private String nom;

    public Utilisateur(String nom) {
        this.nom = nom;
    }

    public void emprunterObjet(Empruntable objet){
        objet.emprunter();
    }

    public void retournerObjet(Empruntable objet){
        objet.retourner();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
