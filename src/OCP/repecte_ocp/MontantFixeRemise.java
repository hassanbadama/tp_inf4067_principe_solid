package OCP.repecte_ocp;

public class MontantFixeRemise implements Remise {
    public double appliquerRemise(double montant) {
        return montant - 10;
    }
}
