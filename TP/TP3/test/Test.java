package test;
import program.Annuaire;
import program.Client;
import util.Saisie;

public class Test {
	public static void main(String[] args) {
	
		Annuaire annuaire = new Annuaire();	
		Client C1 = new Client("Thomas");
		annuaire.ajoutClient(C1);
		Client C2 = new Client("Ahmad");
		annuaire.ajoutClient(C2);
		
		int rep =0; 
		while(rep!=-1){              
			System.out.println("1 ===>  Ajouter un nouveau client"); 
			System.out.println("2 ===>  Afficher la taille de l'annuaire"); 
			System.out.println("3 ===>  Afficher l'annuaire complet"); 
			System.out.println("4 ===>  Rechercher un client par son identifiant"); 
			System.out.println("5 ===>  Supprimer un client par son identifiant"); 
			System.out.println("6 ===>  Crediter le solde d'un client"); 
			System.out.println("7 ===>  Afficher le total des soldes des clients de l'annuaire"); 
			System.out.println("-1 ===>  Quitter"); 
			rep = Saisie.lireEntier("Votre choix ?"); 
			
			if(rep == 1){              
				String nomClient = Saisie.lireChaine("Entrer le nom du client");
				Client C = new Client(nomClient);
				annuaire.ajoutClient(C);
			} else if (rep ==2){ 
				System.out.println(annuaire.taille());
			} else if (rep ==3){ 
				annuaire.afficheAnnuaire();
			} else if (rep ==4){ 
				int id = Saisie.lireEntier("Entre l'id du client recherché");
				System.out.println(annuaire.rechercheParId(id));
			} else if (rep ==5){ 
				int id = Saisie.lireEntier("Entre l'id du client que tu veux supprimer");
				annuaire.supprimer(id);
			} else if (rep ==6){ 
				int id = Saisie.lireEntier("Entre l'id du client que tu veux crediter");
				double somme = Saisie.lireReel("Entre la somme que tu veux crediter");
				annuaire.crediter(id, somme);
			} else if (rep ==7){ 
				System.out.println("le solde total de l'annuaire est " + annuaire.soldeTotal());
			}
		}
		
		
	}
}
