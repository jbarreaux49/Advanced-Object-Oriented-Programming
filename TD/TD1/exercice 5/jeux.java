import java.lang.Math;

public class jeux {
    private int nbrCoups;
    private joueur gagnant;

    public jeux(int nbrCoups) {
        this.nbrCoups = nbrCoups;
    }

    public int getNbrCoups() {
        return this.nbrCoups;
    }

    public void setNbrCoups(int nbrCoups) {
        this.nbrCoups = nbrCoups;
    }

    public void jouer(joueur J1,joueur J2){
        for (int i = 0; i <this.getNbrCoups(); i++) {
            J1.setScore(J1.getScore() + (Math.floor(Math.random() * 6) + 1));
            J2.setScore(J2.getScore() + (Math.floor(Math.random() * 6) + 1));
        }
        System.out.println(J1.getNom() + " a une score de " + J1.getScore());
        System.out.println(J2.getNom() + " a une score de " + J2.getScore());
        if (J1.getScore() > J2.getScore()) {
            this.gagnant = J1;
            System.out.println(this.gagnant.getNom() + " a gagné !");
        } else if (J1.getScore() < J2.getScore()) {
            this.gagnant = J2;
            System.out.println(this.gagnant.getNom() + " a gagné !");
        } else {
            System.out.println("Egalité ! Les deux joueurs ont obtenu le meme score");
        }
        
    }
}
