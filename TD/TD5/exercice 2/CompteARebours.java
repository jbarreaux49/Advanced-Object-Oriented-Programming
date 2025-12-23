import java.util.Date;

public class CompteARebours extends Thread{
    private Date dateDeb;
    private Date dateFin;

    public CompteARebours(long delai){
        this.dateDeb = new Date();
        this.dateFin = new Date(this.dateDeb.getTime() + delai);
    }

    public synchronized long getDateDeb() {
        return this.dateDeb.getTime();
    }

    public synchronized long getDateFin() {
        return this.dateFin.getTime();
    }

    public synchronized void setDateFinLong(long X) {
        this.dateFin.setTime(X);
    }

    public synchronized void majDateFinLong(long delai) {
        this.setDateFinLong(this.getDateFin() + delai);
    }

    public synchronized long getTempsRestant() {
        Date d = new Date();
        return this.getDateFin() - d.getTime();
    }
}