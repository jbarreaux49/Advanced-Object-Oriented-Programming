package util;

/**
 * La classe Passager d'ecrit le passager d'un avion 
 * @author ThomasL9731
 * @version 1.0
 */

public class Passager {
    private String nom;
    private int age;
    private Bagage bagage;


    public Passager(String nom, int age, Bagage bagage) {
        this.nom = nom;
        this.age = age;
        this.bagage = bagage;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Bagage getBagage() {
        return this.bagage;
    }

    public void setBagage(Bagage bagage) {
        this.bagage = bagage;
    }

    @Override
    public String toString() {
        return "{" +
            " nom='" + getNom() + "'" +
            ", age='" + getAge() + "'" +
            ", bagage='" + getBagage() + "'" +
            "}";
    }

}
