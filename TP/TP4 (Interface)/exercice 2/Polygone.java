import java.util.ArrayList;

abstract class Polygone extends FormeGeometrique{
    private ArrayList<Point> points;


    public Polygone(String nom) {
        super(nom);
        this.points = new ArrayList<Point>();
    }

    public ArrayList<Point> getPoints() {
        return this.points;
    }

    
    public double distance(Point P1,Point P2){
        return Math.sqrt(( Math.pow((P1.getX()-P2.getX()),2)+Math.pow((P1.getY()-P2.getY()),2)));
    }

    public double perimetre(){
        double x = 0;
        for (int i = 1; i < points.size(); i++) {
            x += distance(this.getPoints().get(i-1), this.getPoints().get(i));
        }
        x += distance(this.getPoints().get(0), this.getPoints().get(points.size()-1));
        return x;
    }
}
