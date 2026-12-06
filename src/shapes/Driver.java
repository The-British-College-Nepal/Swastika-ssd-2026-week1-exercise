package shapes;
public class Driver {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 10);
        Rectangle r2 = new Rectangle(3, 4);
        System.out.println(r1.toString());
        System.out.println(r2.toString());

        
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(10);
        System.out.println(c1.toString());
        System.out.println(c2.toString());

      
        Ellipse e1 = new Ellipse(6, 10);
        Ellipse e2 = new Ellipse(4, 8);
        System.out.println(e1.toString());
        System.out.println(e2.toString());
    }
}
