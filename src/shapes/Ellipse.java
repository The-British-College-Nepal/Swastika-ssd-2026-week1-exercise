package shapes;

public class Ellipse extends Rectangle {
  
    public Ellipse(int width, int height) {
        super(width, height);
        setSides(0);
    }
    
    public int getArea() {
        double a = getWidth() / 2.0;
        double b = getHeight() / 2.0;
        return (int) (Math.PI * a * b);
    }
    public String toString() {
        return "Ellipse [width=" + getWidth() + ", height=" + getHeight() + 
               ", area=" + getArea() + ", sides=" + getSides() + "]";
    }
}

