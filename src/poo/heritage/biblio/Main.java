package poo.heritage.biblio;

public class Main {
    static void main() {
        Adherent adherent1 = new Adherent("snow", "jon", "jon@snow.com",
                "0612345678", 25, 001);

        Auteur auteur1 = new Auteur("Martin", "George", "george@martin.com",
                "0687451320", 65, 159);

        Livre livre1 = new Livre(2131,"A song of ice and fire", auteur1);

        System.out.println(adherent1);
        System.out.println(livre1);

    }

}
