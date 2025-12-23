public class quartier {
    private batiment[] batiments;

    public quartier() {
        this.batiments = new batiment[100];
    }

    public void ajoutBatiment(batiment B) {
        for (int i = 0; i < batiments.length; i++) {
            if (this.batiments[i] == null) {
                this.batiments[i] = B;
                break;
            }
        }
    }

    public void afficheQuartier() {
        for (int i = 0; i < batiments.length; i++) {
            if (this.batiments[i] != null) {
                System.out.println(batiments[i].toString());
            }

        }
    }

    public int plusGrandBatiement() {
        int x = 0;
        for (int i = 0; i < batiments.length; i++) {
            if (this.batiments[i] != null) {
                if (x < batiments[i].getSurfaceHabitable()) {
                    x = batiments[i].getSurfaceHabitable();
                }
            }
        }
        return x;
    }

}
