package poo.interfaces.empruntable;

public class Livre implements Empruntable{
    private String titre;
    private String auteur;
    private Boolean estEmprunte=false;

    public Livre(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
    }

    @Override
    public void emprunter(){
        setEstEmprunte(true);
        System.out.println("le livre " + titre + " emprunté");
    }

    @Override
    public void retourner(){
        setEstEmprunte(false);
        System.out.println("le livre " + titre + " retourné");

    }

    @Override
    public void afficherDetails(){
        System.out.println(titre);
        System.out.println(estEmprunte);
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public Boolean getEstEmprunte() {
        return estEmprunte;
    }

    public void setEstEmprunte(Boolean estEmprunte) {
        this.estEmprunte = estEmprunte;
    }
}
