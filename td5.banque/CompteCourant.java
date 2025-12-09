import tp5.banque.*;

public class CompteCourant extends Compte {
    double decouvertAutorise;

    public CompteCourant(String numero, double solde, double decouvertAutorise) {
        super(numero, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public boolean retirer(double montant) {
        if (solde >= montant) {
            solde -= montant;
            return true;
        } else {
            return false;
        }
    }
}