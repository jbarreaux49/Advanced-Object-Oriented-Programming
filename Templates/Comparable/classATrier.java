package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.lang.Comparable;

public class classATrier implements Comparable<classATrier> {
    private String nom;
    private int age;

    public classATrier(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    // tri par nom de A a Z
    public int compareTo(classATrier R) {
        return this.nom.compareTo(R.getNom());
    }

    // tri par nom de Z a A
    // public int compareTo(classATrier R){
    // return r.getNom().compareTo(this.nom);
    // }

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

    // import java.util.ArrayList;
    // import java.util.Collections;
    public static void main(String[] args) {
        ArrayList<classATrier> A = new ArrayList<classATrier>();
        Collections.sort(A);
    }
}
