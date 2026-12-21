package model.repository;

import java.util.ArrayList;
import java.util.List;
import model.factory.AdminCreator;
import model.factory.SecretaireCreator;
import model.factory.TechnicienCreator;
import model.utilisateur.Utilisateur;

public class UtilisateurRepository {

    private static UtilisateurRepository instance;

    private final List<Utilisateur> utilisateurs = new ArrayList<>();

    private UtilisateurRepository() {
        // comptes par défaut (créés via le Factory Method)
        utilisateurs.add(new AdminCreator().creer("Administrateur", "admin", "1234"));
        utilisateurs.add(new SecretaireCreator().creer("Sara", "sara", "1111"));
        utilisateurs.add(new TechnicienCreator().creer("Karim", "karim", "2222"));
        utilisateurs.add(new AdminCreator().creer("Meriem", "meriem", "2001"));
        utilisateurs.add(new SecretaireCreator().creer("Mimi", "mimi", "mimi2001"));
    }

    public static UtilisateurRepository getInstance() {
        if (instance == null) {
            instance = new UtilisateurRepository();
        }
        return instance;
    }

    public void ajouter(Utilisateur u)  { utilisateurs.add(u); }
    public List<Utilisateur> getAll()   { return utilisateurs; }

    // retourne null si login/mdp faux
    public Utilisateur authentifier(String login, String mdp) {
        for (Utilisateur u : utilisateurs) {
            if (u.getLogin().equals(login) && u.verifierMotDePasse(mdp)) {
                return u;
            }
        }
        return null;
    }
}
