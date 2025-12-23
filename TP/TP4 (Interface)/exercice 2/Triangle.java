public class Triangle extends Polygone{
    public Triangle(float X1,float Y1,float X2,float Y2,float X3,float Y3){
        super("Triangle");
        Point P1 = new Point(X1, Y1);
        Point P2 = new Point(X2, Y2);
        Point P3 = new Point(X3, Y3);
        this.getPoints().add(P1);
        this.getPoints().add(P2);
        this.getPoints().add(P3);
    }

    
}
