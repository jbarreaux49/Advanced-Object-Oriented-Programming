package test;
import program.Annuaire;
import program.Client;

public class Test2 {
    public static void main(String[] args) {
        Annuaire annuaire = new Annuaire();	
		Client C1 = new Client("Thomas");
		annuaire.ajoutClient(C1);
		Client C2 = new Client("Thomas");
		System.out.println(annuaire.contient(C2));
		
    }
}
