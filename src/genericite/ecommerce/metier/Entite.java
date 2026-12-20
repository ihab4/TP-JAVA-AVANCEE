package genericite.ecommerce.metier;

public class Entite {
    private int id;

    public Entite() {
    }

    public Entite(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Entite{" +
                "id=" + id +
                '}';
    }
}
