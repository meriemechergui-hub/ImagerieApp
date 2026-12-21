package model.utilisateur;

public abstract class Utilisateur {

    protected String nom;
    protected String login;
    protected String motDePasse;

    protected Utilisateur(String nom, String login, String motDePasse) {
        this.nom = nom;
        this.login = login;
        this.motDePasse = motDePasse;
    }

    public String getNom()   { return nom; }
    public String getLogin() { return login; }

    public boolean verifierMotDePasse(String mdp) {
        return motDePasse.equals(mdp);
    }

    public abstract String getRole();

    // action = "AJOUTER", "VOIR", "AVANCER"
    public abstract boolean peut(String action);

    @Override
    public String toString() {
        return nom + " (" + getRole() + ")";
    }
}
