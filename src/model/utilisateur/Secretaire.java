package model.utilisateur;

public class Secretaire extends Utilisateur {
    public Secretaire(String nom, String login, String mdp) { super(nom, login, mdp); }

    @Override
    public String getRole() { return "Secrétaire"; }

    @Override
    public boolean peut(String action) {
        return action.equals("AJOUTER") || action.equals("VOIR");
    }
}
