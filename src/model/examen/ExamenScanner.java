package model.examen;

public class ExamenScanner extends Examen {
    public ExamenScanner(Patient patient) { super(patient); }

    @Override
    public String getType() { return "Scanner"; }

    @Override
    public int getDureeMinutes() { return 20; }
}
