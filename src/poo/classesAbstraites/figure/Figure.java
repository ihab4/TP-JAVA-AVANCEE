package poo.classesAbstraites.figure;

public abstract class Figure {
    private String nom;

    public Figure(String nom) {
        this.nom = nom;
    }

    public abstract double calculerAire();
    public abstract double calculerPerimetre();

    public void afficherDetails(){
        System.out.println(nom);
        System.out.println(this.calculerAire());
        System.out.println(this.calculerPerimetre());
    }


}
