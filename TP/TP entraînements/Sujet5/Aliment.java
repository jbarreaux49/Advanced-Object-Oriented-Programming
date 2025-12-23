import java.time.YearMonth;

public abstract class Aliment implements Perrissable {
    private int datePeremption;
    private String nom;
    private double volume;

    public Aliment(int datePeremption, String nom, double volume) {
        this.datePeremption = datePeremption;
        this.nom = nom;
        this.volume = volume;
    }

    public boolean estPerime(){
        return YearMonth.now().getYear() <= this.getDatePeremption();
    }

    // GETTERS AND SETTERS
    public int getDatePeremption() {
        return this.datePeremption;
    }

    public void setDatePeremption(int datePeremption) {
        this.datePeremption = datePeremption;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getVolume() {
        return this.volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
    
}
