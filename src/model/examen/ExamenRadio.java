package model.examen;

public class ExamenRadio extends Examen {
    public ExamenRadio(Patient patient) { super(patient); }

    @Override
    public String getType() { return "Radio"; }

    @Override
    public int getDureeMinutes() { return 10; }
}
