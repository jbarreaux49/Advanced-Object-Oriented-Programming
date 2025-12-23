package src.program;
public class Video extends Document implements Consultable {
    private String URL;

    public Video(String ref, double prix, String URL) {
        super(ref, prix);
        this.URL = URL;
    }

    public String getURL() {
        return this.URL;
    }

    public void setURL(String URL) {
        this.URL = URL;
    }

    @Override
    public String toString() {
        return super.toString() +
                " URL='" + getURL() + "'";
    }

    public void estConsultable() {
        System.out.println("Cette video est consultable a l'url : " + this.getURL());
    }

}
