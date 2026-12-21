package model.etat;

import model.examen.Examen;

public interface EtatExamen {
    void suivant(Examen e);
    String getNom();
}
