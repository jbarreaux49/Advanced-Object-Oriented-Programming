public class Main {
    public static void main(String[] args) {
        jeux Game = new jeux(40);
        joueur J1 = new joueur("Thomas");
        joueur J2 = new joueur("Arthur");
        Game.jouer(J1, J2);
    }
}
