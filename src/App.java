import DIP.non_respect_dip.ServiceCommand;
import DIP.respect_dip.BaseDeDonnees;
import DIP.respect_dip.MySQLDatabase;
import DIP.respect_dip.*;
import ISP.non_respect_isp.ImprimanteSimple;
import ISP.repect_isp.ImprimanteMultifonction;
import LSP.non_respect_lsp.Oiseau;
import LSP.non_respect_lsp.Pingouin;
import LSP.respect_lsp.Aigle;
import LSP.respect_lsp.OiseauVolant;
import OCP.non_respect_ocp.Facture;
import OCP.repecte_ocp.Facture_respect_ocp;
import OCP.repecte_ocp.PourcentageRemise;
import OCP.repecte_ocp.Remise;
import srp.non_respecter_srp.Employe;
import srp.respect_srp.Employe_srp;
import srp.respect_srp.PaieService;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("***** ça ne repecte pas srp ******!");
        Employe employe = new Employe("hassane", 20);
        employe.genererFichePaie();

                // respect Test SRP
        System.out.println("");
        System.out.println("***** refactoring de srp ******!");
        Employe_srp employe_srp = new Employe_srp("John Doe", 5000);
        PaieService paieService = new PaieService();
        paieService.genererFichePaie(employe_srp);

        // Test OCP
        System.out.println("");
        System.out.println("***** respect pas ocp ******!");

        Facture facture = new Facture();
        System.out.println("pourcentage  "+facture.appliquerRemise(200, "pourcentage"));
        System.out.println("Montant fixe  "+facture.appliquerRemise(20, "montantFixe"));

        System.out.println("");
        System.out.println("***** respect ocp ******!");
        Facture_respect_ocp facture_respect_ocp = new Facture_respect_ocp();
        Remise remise = new PourcentageRemise();
        System.out.println(facture_respect_ocp.appliquerRemise(100, remise));

        // Test LSp
        System.out.println("");
        System.out.println("***** respect pas LSP ******!");
        Oiseau oiseau = new Oiseau();
        oiseau.voler();
        Pingouin pingouin = new Pingouin();
       // pingouin.voler();

        System.out.println("");
        System.out.println("***** respect  LSP ******!");
        OiseauVolant aigle = new Aigle();
        aigle.voler();

        // Test ISP
        System.out.println("");
        System.out.println("***** respect pas ISP ******!");
        ImprimanteSimple ImprimanteSimple = new ImprimanteSimple();
        ImprimanteSimple.scanner();
        ImprimanteSimple.imprimer();

        System.out.println("");
        System.out.println("***** respect ISP ******!");

        ImprimanteSimple imprimanteSimple2 = new ImprimanteSimple();
        imprimanteSimple2.imprimer();
        ImprimanteMultifonction imprimanteMultifonction = new ImprimanteMultifonction();
        imprimanteMultifonction.imprimer();
        imprimanteMultifonction.scanner();

        // Test DIP
        System.out.println("");
        System.out.println("***** respect pas DIP ******!");

        ServiceCommand serviceCommand = new ServiceCommand();
        serviceCommand.traiterCommande("Ajouter");

        System.out.println("");
        System.out.println("***** respect DIP ******!");

        BaseDeDonnees db = new MySQLDatabase();
        ServiceCommande serviceCommande = new ServiceCommande(db);
        serviceCommande.traiterCommande("Commande test");
        
    }
}
