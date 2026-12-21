package view;

import java.util.List;
import java.util.Scanner;
import model.examen.Examen;
import model.utilisateur.Utilisateur;

public class ImagerieView {

    private final Scanner sc = new Scanner(System.in);

    public String[] demanderIdentifiants() {
        System.out.println("\n--- CONNEXION ---");
        System.out.print("Login : ");
        String login = sc.nextLine();
        System.out.print("Mot de passe : ");
        String mdp = sc.nextLine();
        return new String[] { login, mdp };
    }

    public int afficherMenu(Utilisateur u) {
        System.out.println("\n--- SERVICE IMAGERIE --- (" + u + ")");
        if (u.peut("AJOUTER")) System.out.println("1. Ajouter un examen");
        if (u.peut("VOIR"))    System.out.println("2. Voir les examens");
        if (u.peut("AVANCER")) System.out.println("3. Faire avancer un examen (état suivant)");
        System.out.println("9. Se déconnecter");
        System.out.println("0. Quitter");
        System.out.print("Choix : ");
        return lireEntier();
    }

    public String demanderNomPatient() {
        System.out.print("Nom patient : ");
        return sc.nextLine();
    }

    public int demanderAge() {
        System.out.print("Age : ");
        return lireEntier();
    }

    public String demanderTypeExamen() {
        System.out.print("Type (Radio / Scanner / IRM) : ");
        return sc.nextLine();
    }

    public void afficherExamens(List<Examen> liste) {
        if (liste.isEmpty()) System.out.println("Aucun examen.");
        for (int i = 0; i < liste.size(); i++) {
            System.out.println(i + ". " + liste.get(i));
        }
    }

    public int demanderNumero() {
        System.out.print("Numéro de l'examen : ");
        return lireEntier();
    }

    public void afficherMessage(String message) {
        System.out.println(message);
    }

    // lit un entier sans planter ; retourne -1 si ce n'est pas un nombre
    private int lireEntier() {
        String ligne = sc.nextLine();
        try {
            return Integer.parseInt(ligne.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
