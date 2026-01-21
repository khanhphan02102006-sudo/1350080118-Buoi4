
import Circle.Circle;

public class Main {
    public static void main(String[] args) {

        Rectangle r = new Rectangle(5, 3);
        System.out.println(r.toString());
        System.out.println("Area = " + r.getArea());

        Circle c = new Circle(2.0, "blue");
        System.out.println(c.toString());
        System.out.println("Area = " + c.getArea());
    }
}
