package src.program;
public class Client {
    private String nom;
    private int id;
    private static int count = 0;


    public Client(String nom) {
        this.nom = nom;
        this.id = count++;
    }


    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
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
            " nom='" + getNom() + "'" +
            ", id='" + getId() + "'" +
            "}";
    }

}
