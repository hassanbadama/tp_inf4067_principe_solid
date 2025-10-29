package srp.respect_srp;

public class NotificationService {

    public void sendMail(Employe_srp employe) {
        System.out.println("Envoi d'un email à " + employe.getNom());
    }

}
