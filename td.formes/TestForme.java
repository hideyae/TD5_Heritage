public class TestForme {
    public static void main(String[] args) {
        Forme[] formes = {
                new Cercle(2),
                new Rectangle(3, 4),
                new Carre(5)
        };

        for (Forme f : formes) {
            System.out.println("Aire = " + f.aire());
            System.out.println("Périmètre = " + f.perimetre());
            System.out.println("-------------------");
        }
    }
}
