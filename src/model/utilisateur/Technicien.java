package model.utilisateur;

public class Technicien extends Utilisateur {
    public Technicien(String nom, String login, String mdp) { super(nom, login, mdp); }

    @Override
    public String getRole() { return "Technicien"; }

    @Override
    public boolean peut(String action) {
        return action.equals("VOIR") || action.equals("AVANCER");
    }
}
