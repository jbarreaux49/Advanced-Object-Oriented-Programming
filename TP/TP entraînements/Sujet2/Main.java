import Exceptions.TresorerieInsuffisanteException;
import Soldats.*;


public class Main {
    public static void main(String[] args) {
        try {
            Armee A = new Armee(100, 15);
            Chatman C = new Chatman();
            Fantassin F = new Fantassin();
            A.ajouter(C);
            A.ajouter(F);

            Armee A2 = new Armee(100, 5);
            Chevalier C3 = new Chevalier();
            A2.ajouter(C3);
            A2.ajouter(new Fantassin());
            
            A.combattre(A2);
        } catch (TresorerieInsuffisanteException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
