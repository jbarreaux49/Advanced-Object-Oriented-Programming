abstract class Animal {
    private double poids;
    private int age;

    public Animal(double poids, int age) {
        this.poids = poids;
        this.age = age;
    }

    public void manger(){
        System.out.println("je mange");
    }
    
    public void dormir(){
        System.out.println("je dors");
    }
    
}