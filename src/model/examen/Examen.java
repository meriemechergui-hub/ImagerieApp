package model.examen;

import model.etat.EnAttente;
import model.etat.EtatExamen;
import model.observer.Subject;

public abstract class Examen extends Subject {

    public final Patient patient;
    private EtatExamen etat = new EnAttente();

    protected Examen(Patient patient) {
        this.patient = patient;
    }

    public abstract String getType();
    public abstract int getDureeMinutes();

    // l'état change d'abord, puis on notifie (état cohérent)
    public void setEtat(EtatExamen etat) {
        this.etat = etat;
        notifyObservers();
    }

    public String getStatut() { return etat.getNom(); }

    public void avancer() { etat.suivant(this); }

    @Override
    public String toString() {
        return getType() + " pour " + patient.nom
             + " (" + getDureeMinutes() + " min) - " + getStatut();
    }
}
