package program;
public class Client {
    private int numeroClient;
    private String nom;
    private double solde;
    private static int cptClient = 0;


    public Client(String nom) {
        this.nom = nom;
        this.numeroClient = cptClient++;
        this.solde = 0;
    }

    public int getNumeroClient() {
        return this.numeroClient;
    }

    public void setNumeroClient(int numeroClient) {
        this.numeroClient = numeroClient;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getSolde() {
        return this.solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }


    @Override
    public String toString() {
        return "{" +
            " numeroClient='" + this.getNumeroClient() + "'" +
            ", nom='" + this.getNom() + "'" +
            ", solde='" + this.getSolde() + "'" +
            "}";
    }

    public boolean equals(Client C) {
        if (C.getNom() == this.getNom()) {
            return true;
        } else {
            return false;
        }
    }
}