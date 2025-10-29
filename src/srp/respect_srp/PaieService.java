package srp.respect_srp;

public class PaieService {
    public void genererFichePaie(Employe_srp employe) {
        System.out.println("Fiche de paie générée pour " + employe.getNom()+ " Salaire "+ employe.getSalaire());
    }

}
