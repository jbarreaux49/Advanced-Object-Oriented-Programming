public class personnage {
    private String prenom;
    private int pdv;

    public personnage(String prenom, int pdv) { // constructeur avec paramètres
        this.prenom = prenom;
        this.pdv = pdv;
    }

    public personnage() { // constructeur par défaut
        this.prenom = "No name";
        this.pdv = 100;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public int getPdv() {
        return this.pdv;
    }

    public void crier() {
        System.out.println("Je m'appelle " + this.getPrenom());
    }
    public static void main(String[] args) {
        personnage noName = new personnage(); // premier constructeur sans paramètre
        personnage ahmad = new personnage("Ahmad",150); // deuxieme constructeur avec paramètres
        ahmad.crier();
        noName.crier();

    }
}



