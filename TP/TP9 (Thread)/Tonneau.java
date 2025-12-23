/**
 * Tonneau
 */
public class Tonneau extends Thread {
    private String nom;
    private int volume;
    private int debit;
    private Tonneau tonneau;
    private static int volMax;

    public Tonneau(String nom, int volume, int debit, Tonneau tonneau) {
        this.nom = nom;
        if (volume > volMax) {
            this.volume = volMax;
        } else {
            this.volume = volume;
        }
        this.debit = debit;
        this.tonneau = tonneau;
    }

    public static void setVolMax(int vol){
        volMax = vol;
    }

    public boolean vide() {
        return this.volume <= 0;
    }

    public synchronized int ajoutVolume(int volume) {
        this.volume += volume;
        System.out.println("Ajout de " + volume + " litres au tonneau " + this.nom);
        if (this.volume > volMax) {
            System.out.println("Le tonneau déborde ....");
            this.volume = volMax;
        }
        System.out.println("Nouveau volume de " + this.nom + " : " + this.volume);
        System.out.println();
        return volume;
    }

    public synchronized int retirerVolume(int volume) {
        if (volume > this.volume) {
            System.out.println("Fuite du tonneau " + this.nom + " de " + this.volume + " litres.");
            this.volume = 0;
            System.out.println("Nouveau volume de " + this.nom + " : " + this.volume + " litre.");
            System.out.println();
            if (this.tonneau != null) {
                tonneau.ajoutVolume(volume);
            }
        } else {
            System.out.println("Fuite du tonneau " + this.nom + " de " + this.volume + " litres.");
            this.volume -= volume ;
            System.out.println("Nouveau volume de " + this.nom + " : " + this.volume + " litres.");
            System.out.println();
            if (this.tonneau != null) {
                tonneau.ajoutVolume(volume);
            }
        }
        return volume;
    }

    public synchronized void retirerBouchon() throws InterruptedException {
        while (!this.vide()) {
            retirerVolume(this.debit);
            Thread.sleep(1000);
        }
    }

    // GETTER SETTER

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getVolume() {
        return this.volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public int getDebit() {
        return this.debit;
    }

    public void setDebit(int debit) {
        this.debit = debit;
    }

    public Tonneau getTonneau() {
        return this.tonneau;
    }

    public void setTonneau(Tonneau tonneau) {
        this.tonneau = tonneau;
    }

}