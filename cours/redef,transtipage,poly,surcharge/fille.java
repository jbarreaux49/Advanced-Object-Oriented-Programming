public class fille extends mere {
    private String age; 

    public void manger() { // Polymorphisme car classe mère possède une methode manger qui est redéfini
        System.out.println("Fille mange");
    }
}
