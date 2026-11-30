package poo.interfaces.empruntable;

public class GestionBibliothequeApp {
    static void main() {

        Empruntable liv1 = new Livre("A son Of Ice And Fire", "George RR Martin");
        Empruntable liv2 = new Livre("L'étranger", "Albert Camus");

        Empruntable dvd1 = new Dvd("Fight Club", "David Fincher");
        Empruntable dvd2 = new Dvd("Inglorious Basterds", "Quentin Tarantino");
        Empruntable dvd3 = new Dvd("Inception", "Christopher Nolan");

        Utilisateur util1 = new Utilisateur("ihab");
        Utilisateur util2 = new Utilisateur("mohamed");

        util1.emprunterObjet(liv1);
        util1.emprunterObjet(dvd2);
        util1.retournerObjet(liv1);

        util2.emprunterObjet(liv2);
        util2.emprunterObjet(dvd1);

    }

}
