package model.etat;

import model.examen.Examen;

public class Termine implements EtatExamen {
    @Override
    public void suivant(Examen e) {
        System.out.println("Cet examen est déjà terminé.");
    }

    @Override
    public String getNom() { return "Terminé"; }
}
