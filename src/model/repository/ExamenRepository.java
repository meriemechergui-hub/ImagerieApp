package model.repository;

import java.util.ArrayList;
import java.util.List;
import model.examen.Examen;

public class ExamenRepository {

    private static ExamenRepository instance;

    private final List<Examen> examens = new ArrayList<>();

    private ExamenRepository() { }

    public static ExamenRepository getInstance() {
        if (instance == null) {
            instance = new ExamenRepository();
        }
        return instance;
    }

    public void ajouter(Examen e)   { examens.add(e); }
    public List<Examen> getAll()    { return examens; }
    public Examen get(int i)        { return examens.get(i); }
}
