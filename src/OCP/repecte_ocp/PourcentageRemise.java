package OCP.repecte_ocp;

public class PourcentageRemise implements Remise {
    public double appliquerRemise(double montant) {
        return montant * 0.9;
    }
}
