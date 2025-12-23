public class Oiseau extends Animal implements Volant{

    public Oiseau(double poids,int age) {
        super(poids, age);
    }

    public void voler() {
        System.out.println("je vole");
    }
}
