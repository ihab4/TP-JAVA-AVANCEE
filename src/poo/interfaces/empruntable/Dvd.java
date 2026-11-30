package poo.interfaces.empruntable;

public class Dvd implements Empruntable{
    private String titre;
    private String realisateur;
    private Boolean estEmprunte;

    public Dvd(String titre, String realisateur) {
        this.titre = titre;
        this.realisateur = realisateur;
    }

    @Override
    public void emprunter(){
        setEstEmprunte(true);
        System.out.println("le DVD " + titre + " emprunté");
    }

    @Override
    public void retourner(){
        setEstEmprunte(false);
        System.out.println("le DVD " + titre + " retourné");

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

    public String getRealisateur() {
        return realisateur;
    }

    public void setRealisateur(String realisateur) {
        this.realisateur = realisateur;
    }

    public Boolean getEstEmprunte() {
        return estEmprunte;
    }

    public void setEstEmprunte(Boolean estEmprunte) {
        this.estEmprunte = estEmprunte;
    }
}
