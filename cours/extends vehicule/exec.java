public class exec {
    public static void main(String[] args) {
        moto M = new moto("ducatti", 90);
        voiture V = new voiture("fiat", 150);
        moto lesMoto[];
        lesMoto = new moto[5];
        lesMoto[0] = M;
        M.demarer();
        V.demarer();
        M.avancer();

    }
}
