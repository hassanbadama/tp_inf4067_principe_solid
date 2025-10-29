package OCP.repecte_ocp;

public class Facture_respect_ocp {
    public double appliquerRemise(double montant, Remise remise) {
        return remise.appliquerRemise(montant);
    }
}
