package srp.non_respecter_srp;
///ca repecte pas srp
public class Employe {

    private String nom;
    private double salaire;

    public Employe(String nom, double salaire) {
        this.nom = nom;
        this.salaire = salaire;
    }

    public void genererFichePaie() {
        System.out.println("Fiche de paie générée pour " + nom +" Salaire "+salaire);
    }

    public void sendMail() {
        System.out.println("Envoi d'un email à " + nom);
    }

}
