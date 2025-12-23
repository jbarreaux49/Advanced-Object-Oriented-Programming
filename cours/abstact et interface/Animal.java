// une classe abstraite est une classe qui ne peut etre instanciée
public abstract class Animal {
    private String Nom;

    public Animal(String Nom) {
        this.Nom = Nom;
    }

    public void manger() {
        System.out.println("Je me nourris");
    }

    // Les methodes abstraites doivents être implémenté par les classe qui hérite
    public abstract void deplacer();
}