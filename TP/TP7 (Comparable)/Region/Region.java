package Region;
import java.lang.Comparable;

public class Region implements Comparable<Region>{
    private String type;
    private String nom;
    private int POP;
    private int PIB;
    private int nbCommune;
    private int superficie;

    public Region(String type, String nom, int POP, int PIB, int nbCommune, int superficie) {
        this.type = type;
        this.nom = nom;
        this.POP = POP;
        this.PIB = PIB;
        this.nbCommune = nbCommune;
        this.superficie = superficie;
    }

    // tri par nom de A a Z
    public int compareTo(Region R){
        return this.nom.compareTo(R.getNom());
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPOP() {
        return this.POP;
    }

    public void setPOP(int POP) {
        this.POP = POP;
    }

    public int getPIB() {
        return this.PIB;
    }

    public void setPIB(int PIB) {
        this.PIB = PIB;
    }

    public int getNbCommune() {
        return this.nbCommune;
    }

    public void setNbCommune(int nbCommune) {
        this.nbCommune = nbCommune;
    }

    public int getSuperficie() {
        return this.superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }


    @Override
    public String toString() {
        return "{" +
            " type='" + getType() + "'" +
            ", nom='" + getNom() + "'" +
            ", POP='" + getPOP() + "'" +
            ", PIB='" + getPIB() + "'" +
            ", nbCommune='" + getNbCommune() + "'" +
            ", superficie='" + getSuperficie() + "'" +
            "}";
    }


}