import java.util.Map;
import java.util.HashMap;

public class dico {

    Map<Integer, compte> Comptes;
    int taille;

    public dico () {
        Comptes = new HashMap<Integer, compte>();
    }

    public compte at (int key) {
        return this.Comptes.get(key);
    }

    public void atput(int key,compte C) {
        Comptes.put(key, C);
    }
}
