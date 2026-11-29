package poo.classesAbstraites.figure;

public class Main {
    static void main() {
        Figure rec = new Rectangle("rectangle", 12, 4);
        Figure cerc = new Cercle("cercle", 3);

        rec.afficherDetails();
        cerc.afficherDetails();
    }
}
