package model.etat;

import model.examen.Examen;

public class EnCours implements EtatExamen {
    @Override
    public void suivant(Examen e) { e.setEtat(new Termine()); }

    @Override
    public String getNom() { return "En cours"; }
}
