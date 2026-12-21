package model.factory;

import model.utilisateur.Technicien;
import model.utilisateur.Utilisateur;

public class TechnicienCreator extends UtilisateurCreator {
    @Override
    protected Utilisateur creerUtilisateur(String nom, String login, String mdp) {
        return new Technicien(nom, login, mdp);
    }
}
