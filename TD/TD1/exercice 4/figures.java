abstract class figures {
    private double centreX;
    private double centreY;

    public figures(double centreX, double centreY) {
        this.centreX = centreX;
        this.centreY = centreY;
    }

    public double getCentreX() {
        return this.centreX;
    }

    public void setCentreX(double centreX) {
        this.centreX = centreX;
    }

    public double getCentreY() {
        return this.centreY;
    }

    public void setCentreY(double centreY) {
        this.centreY = centreY;
    }

    abstract double perimetre();
    abstract double surface();

}
