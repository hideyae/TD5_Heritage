import tp5.devices.*;

public class Imprimente extends Appareil {
    int resolution;
    
    public Imprimente(String marque, String modele, int resolution) {
        super(marque);
        this.resolution = resolution;
    }
    public void allumer() {
        System.out.println("L'imprimante " + marque + " est allumée.");
    }
}
