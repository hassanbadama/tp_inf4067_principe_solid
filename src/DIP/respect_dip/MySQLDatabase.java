package DIP.respect_dip;

public class MySQLDatabase implements BaseDeDonnees {

    public void sauvegarderCommande(String commande) {
        System.out.println("Commande enregistrée en MySQL");
    }

}
