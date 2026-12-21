package model.examen;

public class ExamenIRM extends Examen {
    public ExamenIRM(Patient patient) { super(patient); }

    @Override
    public String getType() { return "IRM"; }

    @Override
    public int getDureeMinutes() { return 45; }
}
