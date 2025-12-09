public abstract class Compte {
    protected String numero;
    protected double solde;

    public Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    public void deposer(double montant) {
        solde += montant;
    }

    public abstract boolean retirer(double montant);

    public void afficherSolde() {
        System.out.println("Le solde du compte " + numero + " est de " + solde + " euros.");
    }
}
