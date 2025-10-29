package OCP.non_respect_ocp;

public class Facture {
    public double appliquerRemise(double montant, String typeRemise) {
        if (typeRemise.equals("pourcentage")) {
            return montant * 0.9;
        } else if (typeRemise.equals("montantFixe")) {
            return montant - 10;
        }
        return montant;
    }

}
