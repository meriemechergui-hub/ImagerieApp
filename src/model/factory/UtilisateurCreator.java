package model.factory;

import model.utilisateur.Utilisateur;

// Creator du Factory Method
public abstract class UtilisateurCreator {

    // FACTORY METHOD
    protected abstract Utilisateur creerUtilisateur(String nom, String login, String mdp);

    // logique métier : validation commune à tous les rôles
    public Utilisateur creer(String nom, String login, String mdp) {
        if (login == null || login.isBlank() || mdp == null || mdp.isBlank()) {
            throw new IllegalArgumentException("Login et mot de passe obligatoires");
        }
        return creerUtilisateur(nom, login, mdp);
    }
}
