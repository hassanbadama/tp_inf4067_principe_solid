package DIP.respect_dip;

public class ServiceCommande {
    private BaseDeDonnees db;

    public ServiceCommande(BaseDeDonnees db) {
        this.db = db;
    }

    public void traiterCommande(String commande) {
        db.sauvegarderCommande(commande);
    }

}
