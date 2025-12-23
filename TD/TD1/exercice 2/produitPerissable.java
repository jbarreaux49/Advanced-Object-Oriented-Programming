/**
 * produitPerissable
 */
public class produitPerissable extends produit{

    private int dateFabrication;
    private int nbrJourConservation;
    private boolean refrigéré;

    public produitPerissable(int dateFabrication, int nbrJourConservation, boolean refrigéré,int prix,String nom) {
        super(nom, prix);
        this.dateFabrication = dateFabrication;
        this.nbrJourConservation = nbrJourConservation;
        this.refrigéré = refrigéré;
    }


    public int getDateFabrication() {
        return this.dateFabrication;
    }

    public void setDateFabrication(int dateFabrication) {
        this.dateFabrication = dateFabrication;
    }

    public int getNbrJourConservation() {
        return this.nbrJourConservation;
    }

    public void setNbrJourConservation(int nbrJourConservation) {
        this.nbrJourConservation = nbrJourConservation;
    }

    public boolean getRefrigéré() {
        return this.refrigéré;
    }

    public void setRefrigéré(boolean refrigéré) {
        this.refrigéré = refrigéré;
    }


}