// implements Volant,AutreInterface => pour implémenter plusieurs interfaces
public class Poulet extends Animal implements Volant, Volante {
    private int plumes;

    public Poulet(int plumes, String Nom) {
        super(Nom);
        this.plumes = plumes;
    }

    // Methode abstraite de la classe Animal
    public void deplacer() {
        System.out.println("Je vole");
    }

    // Methode voler de l'interface Volant
    public void voler() {
        System.out.println("Je vole");
    }
}
