package shapes;

public abstract class Shape {

    private int sides;

    public int getSides() {
        return sides;
    }

    public void setSides(int sides) {
        this.sides = sides;
    }

   
    public abstract int getArea();

   
    public Shape(int sides) {
        this.sides = sides;
    }
}
