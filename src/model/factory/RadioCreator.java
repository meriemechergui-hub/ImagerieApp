package model.factory;

import model.examen.Examen;
import model.examen.ExamenRadio;
import model.examen.Patient;

public class RadioCreator extends ExamenCreator {
    @Override
    protected Examen creerExamen(Patient patient) {
        return new ExamenRadio(patient);
    }
}
