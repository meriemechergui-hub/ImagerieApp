package model.factory;

import model.examen.Examen;
import model.examen.Patient;
import model.observer.PersonnelObserver;

// Creator du Factory Method
public abstract class ExamenCreator {

    // FACTORY METHOD : les sous-classes choisissent le produit
    protected abstract Examen creerExamen(Patient patient);

    // logique métier qui utilise le produit sans connaître sa classe
    public Examen planifier(Patient patient) {
        Examen e = creerExamen(patient);
        e.attach(new PersonnelObserver());   // abonnement Observer
        return e;
    }
}
