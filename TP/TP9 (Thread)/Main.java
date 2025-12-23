public class Main {
    public static void main(String[] args) {
        Tonneau.setVolMax(12);
        Tonneau T1 = new Tonneau("T1", 5, 1, null);
        Tonneau T2 = new Tonneau("T2", 12, 4, T1);
        try {
            T2.retirerBouchon();   
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
