package srp.respect_srp;

public class Employe_srp {
    private String nom;
    private double salaire;

    public Employe_srp(String nom, double salaire) {
        this.nom = nom;
        this.salaire = salaire;
    }

    public String getNom() {
        return nom;
    }

    public double getSalaire() {
        return salaire;
    }

}
