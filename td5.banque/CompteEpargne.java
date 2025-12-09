import tp5.banque.*;

public class CompteEpargne extends Compte {
    double tauxInteret;

    public CompteEpargne(String numero, double solde, double tauxInteret) {
        super(numero, solde);
        this.tauxInteret = tauxInteret;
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