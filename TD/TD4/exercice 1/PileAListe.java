public class PileAListe implements Pile{
    public class maillon {
        private Object val;
        private maillon précédent;

        public Object getVal() {
            return this.val;
        }   
        
        public Object getPrécedent() {
            return this.précédent;
        }   

        public maillon(maillon précédent,Object O) {
            this.val = O;
            this.précédent = précédent;
        }
    }

    private maillon sommet;

    public maillon getSommet() {
        return this.sommet;
    }

    public void setSommet(maillon sommet) {
        this.sommet = sommet;
    }

    public PileAListe() {
        this.sommet = null;
    }

    public void empile(Object O){
        maillon M = new maillon(sommet, O);
        this.sommet = M;
    }

    public boolean pileVide(){
        return this.sommet == null;
    }

    public void depile(){
        if(!this.pileVide()){
            this.sommet = this.sommet.précédent;
        }
    }

    public Object sommet(){
        return this.sommet;
    }


    public void affiche(){
        maillon M = new maillon(sommet.précédent, sommet);
        M.val = sommet.val;
        while (this.getSommet() != null) {
            System.out.println(this.getSommet().getVal());
            this.sommet = this.sommet.précédent;
        }
        this.sommet = M;
    }
}
