public class Main {
    public static void main(String[] args) {
        int a = 4, b = 0;
        try {
            int r = a / b;
        } catch (Throwable e) {
            e.printStackTrace();
            System.out.println("division impossible");
        } finally {
            System.out.println("merci d'avoir utilisé notre programme");
        }
    }
}