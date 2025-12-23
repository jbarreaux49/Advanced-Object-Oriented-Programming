// Produit => produit perrissable
// Produit => vetement => vetement de mode

public class exec {
    public static void main(String[] args) {
        vetementMode H = new vetementMode("saison", "nom", 2, "pays", 45, "type");
        H.montrer();
        System.out.println(H.getNom());
    }
}
