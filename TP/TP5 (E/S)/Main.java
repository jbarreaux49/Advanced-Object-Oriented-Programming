import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Calculatrice C = new Calculatrice();
        try {
            C.ecrireOperation();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
