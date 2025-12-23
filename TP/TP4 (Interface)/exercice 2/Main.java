public class Main {
    public static void main(String[] args) {
        Rectangle R = new Rectangle(1, 1, 2, 2, 3, 1, 0, 0);
        Triangle T = new Triangle(1, 2, 2, 3, 3, 4);
        System.out.println(R.perimetre());
        System.out.println(T.perimetre());

    }
}
