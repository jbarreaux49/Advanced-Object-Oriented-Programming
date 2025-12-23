package util;
import java.lang.Comparable;

public class Bagage implements Comparable<Bagage>{
    private int poids;
    private int id;
    private static int idNonUtilisee = 0;

    public Bagage(int poids) {
        this.poids = poids;
        this.id = idNonUtilisee++;
    }

    public int compareTo(Bagage B){
        return B.getPoids() -  this.poids;
    }

    public int getPoids() {
        return this.poids;
    }

    public void setPoids(int poids) {
        this.poids = poids;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }


    @Override
    public String toString() {
        return "{" +
            " poids='" + getPoids() + "'" +
            ", id='" + getId() + "'" +
            "}";
    }

}