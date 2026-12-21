package model.factory;

import model.examen.Examen;
import model.examen.ExamenIRM;
import model.examen.Patient;

public class IRMCreator extends ExamenCreator {
    @Override
    protected Examen creerExamen(Patient patient) {
        return new ExamenIRM(patient);
    }
}
