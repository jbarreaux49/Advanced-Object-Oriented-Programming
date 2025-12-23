public class Equipe extends Thread {
    private static CompteARebours cReb;
    private int tReflexion;
    private int tRetard;

    public Equipe(String nom) {
        super(nom);
    }

    public synchronized int reflexion() throws InterruptedException {
        this.tReflexion = (int) (Math.random() * 6);
        Thread.sleep(this.tReflexion * 1000);
        this.tRetard = (int) (Math.random() * 6);
        return this.tRetard;
    }

    public static synchronized CompteARebours getCReb(){
        return cReb;
    }

    public static synchronized void setCReb(long x){
        cReb = new CompteARebours(x);
    }

    public synchronized void run() {
        try {
            // this.reflexion retourne un int que l'on envoie directement dans maj
            cReb.majDateFinLong(this.reflexion() * 1000);
            System.out.println(super.getName() + " temps de reflexion : " + this.tReflexion +  " secondes temps de retard : " + this.tRetard + " secondes");
        } catch (InterruptedException e) {
            e.getMessage();
        }
    }

}
