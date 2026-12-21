package model.etat;

import model.examen.Examen;

public class EnAttente implements EtatExamen {
    @Override
    public void suivant(Examen e) { e.setEtat(new EnCours()); }

    @Override
    public String getNom() { return "En attente"; }
}
