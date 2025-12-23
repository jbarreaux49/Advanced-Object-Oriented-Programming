import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class triSimple {
    private Integer[] tab;
    private int capacite;
    private int nbElements;

    public triSimple(int capacite) {
        this.capacite = capacite;
        this.tab = new Integer[this.capacite];
        this.nbElements = 0;
    }

    public void echange(int x, int n)
    {
        int aux = x;
        x = n;
        n = aux;
    }

    public void inserer(int x) {
        this.tab[this.nbElements] = x;
        this.nbElements++;
        if (this.nbElements > 2) {
            for (int i = 0; i < this.nbElements; i++)
            {
                for (int j = i+1; j > 0; j--)
                {
                    if (this.tab[j] < this.tab[j-1])
                    {
                        this.echange(this.tab[j],this.tab[j-1]);
                    }
                }   
            }   
        }
    }

    public void supprimer(int x) {
        List<Integer> tempList = new ArrayList<Integer>(Arrays.asList(tab));
        tempList.remove(x);
        this.nbElements--;
        for (int i = 0; i < this.capacite; i++) {
            this.tab = tempList.toArray(new Integer[i]);
        }
    }

    public void affiche() {
        for (int i = 0; i < this.nbElements; i++) {
            System.out.println(this.tab[0]);
        }
    }

}