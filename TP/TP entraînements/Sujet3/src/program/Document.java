package src.program;
import java.lang.Comparable;

public abstract class Document  implements Comparable<Document> {
    private String ref;
    private double prix;

    public Document(String ref, double prix) {
        this.ref = ref;
        this.prix = prix;
    }

    public int compareTo(Document D){
        return (int) Math.round(D.getPrix() - this.getPrix());
    }

    public String getRef() {
        return this.ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public double getPrix() {
        return this.prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }


    @Override
    public String toString() {
        return 
            " ref='" + getRef() + "'" +
            ", prix='" + getPrix() + "'";
    }


}
