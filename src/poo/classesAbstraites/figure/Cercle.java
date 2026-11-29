package poo.classesAbstraites.figure;

public class Cercle extends Figure{
    private double rayon;

    public Cercle(String nom, double rayon) {
        super(nom);
        this.rayon = rayon;
    }

    public double calculerAire(){
        return Math.PI * Math.pow(rayon, 2);
    }

    public double calculerPerimetre() {
        return 2 * Math.PI * rayon;
    }

    public void afficherDetails() {
        super.afficherDetails();
    }
}
