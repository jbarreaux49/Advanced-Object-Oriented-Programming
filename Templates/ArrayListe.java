import java.util.ArrayList;

public class ArrayListe {
    private ArrayList<Object> list;

    public ArrayListe(){
        this.list = new ArrayList<Object>();
    }

    public void ajoutObj(Object O){
        this.list.add(O);
    }

    public void removeObj(Object O){
        this.list.remove(O);
    }
    
}
