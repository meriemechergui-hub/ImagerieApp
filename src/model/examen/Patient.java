package model.examen;

public class Patient {
    public final String nom;
    public final int age;

    public Patient(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    @Override
    public String toString() {
        return nom + " (" + age + " ans)";
    }
}
