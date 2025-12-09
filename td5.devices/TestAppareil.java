import java.util.List;

import tp5.devices.*;

public class TestAppareil {
    public static void main(String[] args) {
        List<Appareil> appareils;

        appareils.add(new Imprimante("HP", 1200));
        appareils.add(new Scanner("Epson", 30));

        for (Appareil a : appareils) {
            a.allumer();
            a.afficherInfos();
            System.out.println("----------------------");
        }
    }
}
