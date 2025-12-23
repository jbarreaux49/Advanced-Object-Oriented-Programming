public class Poulet extends Oiseau{
    public Poulet(double poids,int age) {
        super(poids, age);
    }

    @Override
    public void voler() {
        System.out.println("Je ne suis pas capable de voler");
    }
}
