public class Id {
    private static int cptClient = 0;
    private int numeroClient;

    public Id(String nom) {
        this.nom = nom;
        this.numeroClient = cptClient++;
        this.solde = 0;
    }

}
