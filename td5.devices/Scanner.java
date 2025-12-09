import tp5.devices.*;

public class Scanner extends Appareil {
    int vitesse;

    public Scanner(String marque, String modele, int vitesse) {
        super(marque);
        this.vitesse = vitesse;
    }

    public void allumer() {
        System.out.println("Le scanner " + marque + " est allumé.");
    }
}
