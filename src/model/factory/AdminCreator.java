package model.factory;

import model.utilisateur.Admin;
import model.utilisateur.Utilisateur;

public class AdminCreator extends UtilisateurCreator {
    @Override
    protected Utilisateur creerUtilisateur(String nom, String login, String mdp) {
        return new Admin(nom, login, mdp);
    }
}
