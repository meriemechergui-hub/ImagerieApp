package model.utilisateur;

public class Admin extends Utilisateur {
    public Admin(String nom, String login, String mdp) { super(nom, login, mdp); }

    @Override
    public String getRole() { return "Admin"; }

    @Override
    public boolean peut(String action) { return true; }
}
