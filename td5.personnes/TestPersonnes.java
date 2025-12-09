import java.util.List;

import tp5.personnes.*;

public class TestPersonnes {
    List<Personne> Personnes;

    personnes.add(new Personne("AAAAA", "Deyae", 19));
    personnes.add(new Etudiant("BBBBB", "Jihane", 18, "G.I"));
    personnes.add(new Enseignant("DDDDD", "Aya", 17, "G.I"));

    for (Personne p : personnes) {
        p.sePresenter();
        System.out.println("------------------");
    }

}
