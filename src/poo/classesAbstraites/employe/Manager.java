package poo.classesAbstraites.employe;

public class Manager extends Employe{
    private String service;

    public Manager(){

    }

    public Manager(String nom, String prenom, String email, String tel, double salaire, String service) {
        super(nom, prenom, email, tel, salaire);
        this.service = service;
    }

    @Override
    public double calculerSalaire() {
        return this.getSalaire() + (this.getSalaire()*0.2);
    }

    @Override
    public String toString() {
        return "Manager{" +
                super.toString() +
                ", " +
                "service='" + service + '\'' +
                '}';
    }
}
