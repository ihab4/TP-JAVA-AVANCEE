package poo.classesAbstraites.employe;

public class Main {
    static void main() {
        Ingenieur ing1 = new Ingenieur("lannister", "tyrion", "tyrion@lannister.com", "0612345678",
                100000, "dev");
        Manager manag1 = new Manager("lannister", "jaime", "jaime@lannister.com", "0612345678",
                150000, "marketing");

        System.out.println(ing1 + "\nSalaire actuel : " + ing1.getSalaire()+
                " nouveau salaire : " + ing1.calculerSalaire());
        System.out.println(manag1 + "\nSalaire actuel : " + manag1.getSalaire()+
                " nouveau salaire : " + manag1.calculerSalaire());
    }
}
