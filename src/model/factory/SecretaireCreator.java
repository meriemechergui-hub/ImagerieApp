package model.factory;

import model.utilisateur.Secretaire;
import model.utilisateur.Utilisateur;

public class SecretaireCreator extends UtilisateurCreator {
    @Override
    protected Utilisateur creerUtilisateur(String nom, String login, String mdp) {
        return new Secretaire(nom, login, mdp);
    }
}
