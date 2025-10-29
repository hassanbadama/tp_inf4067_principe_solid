package DIP.non_respect_dip;

import DIP.respect_dip.BaseDeDonnees;

public class ServiceCommand {

    private MySQLDatabase db = new MySQLDatabase();

    // public ServiceCommande(BaseDeDonnees db2) {
    //     //TODO Auto-generated constructor stub
    // }

    public void traiterCommande(String commande) {
        db.sauvegarderCommande(commande);
    }

}
