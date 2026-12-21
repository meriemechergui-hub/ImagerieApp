package controller;

import model.examen.Examen;
import model.examen.Patient;
import model.factory.ExamenCreator;
import model.factory.IRMCreator;
import model.factory.RadioCreator;
import model.factory.ScannerCreator;
import model.repository.ExamenRepository;
import model.repository.UtilisateurRepository;
import model.utilisateur.Utilisateur;
import view.ImagerieView;

public class ImagerieController {

    private final ImagerieView view = new ImagerieView();

    // Singleton
    private final ExamenRepository repo = ExamenRepository.getInstance();

    private Utilisateur connecter() {
        Utilisateur user = null;
        for (int i = 0; i < 3 && user == null; i++) {
            String[] id = view.demanderIdentifiants();
            user = UtilisateurRepository.getInstance().authentifier(id[0], id[1]);
            if (user == null) view.afficherMessage("Login ou mot de passe incorrect.");
        }
        return user;
    }

    // Le SEUL endroit qui choisit le ConcreteCreator
    private ExamenCreator choisirCreator(String type) {
        switch (type.trim().toLowerCase()) {
            case "irm":     return new IRMCreator();
            case "scanner": return new ScannerCreator();
            case "radio":   return new RadioCreator();
            default:
                throw new IllegalArgumentException("Type d'examen invalide : " + type);
        }
    }

    public void demarrer() {

        Utilisateur user = connecter();
        if (user == null) {
            view.afficherMessage("Trop de tentatives. Fermeture.");
            return;
        }

        while (true) {

            int choix = view.afficherMenu(user);

            if (choix == 1 && user.peut("AJOUTER")) {

                try {
                    String nom  = view.demanderNomPatient();
                    int age     = view.demanderAge();
                    String type = view.demanderTypeExamen();

                    if (age < 0) throw new IllegalArgumentException("Age invalide");

                    ExamenCreator creator = choisirCreator(type);   // Factory Method
                    Examen e = creator.planifier(new Patient(nom, age));

                    repo.ajouter(e);
                    view.afficherMessage("Examen ajouté !");
                } catch (IllegalArgumentException ex) {
                    view.afficherMessage("Erreur : " + ex.getMessage());
                }

            } else if (choix == 2 && user.peut("VOIR")) {

                view.afficherExamens(repo.getAll());

            } else if (choix == 3 && user.peut("AVANCER")) {

                view.afficherExamens(repo.getAll());
                int num = view.demanderNumero();

                if (num >= 0 && num < repo.getAll().size()) {
                    repo.get(num).avancer();                        // State + Observer
                } else {
                    view.afficherMessage("Numéro invalide.");
                }

            } else if (choix == 9) {

                view.afficherMessage("Déconnexion...");
                user = connecter();
                if (user == null) {
                    view.afficherMessage("Trop de tentatives. Fermeture.");
                    return;
                }

            } else if (choix == 0) {
                break;

            } else {
                view.afficherMessage("Action non autorisée ou invalide.");
            }
        }
    }
}
