package model.factory;

import model.examen.Examen;
import model.examen.ExamenScanner;
import model.examen.Patient;

public class ScannerCreator extends ExamenCreator {
    @Override
    protected Examen creerExamen(Patient patient) {
        return new ExamenScanner(patient);
    }
}
