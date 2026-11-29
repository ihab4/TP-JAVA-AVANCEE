package poo.heritage.vehicule;

public class Main {
    static void main() {
        Vehicule voiture = new Voiture("BMW", 750000, "M5C", 2026);
        Vehicule moto = new Moto("Panigale", 200000, "Ducati", 20);
        Vehicule avion = new Avion("A320", 1_220_200_020, "Airbus", 840);

        System.out.println("---- Voiture ------");
        voiture.afficherInformations();
        voiture.emettreSon();

        System.out.println("---- Moto ------");
        moto.afficherInformations();
        moto.emettreSon();

        System.out.println("---- Avion ------");
        avion.afficherInformations();
        avion.emettreSon();
    }
}
