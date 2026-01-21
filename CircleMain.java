public class Circle {
    private double radius;
    private String color;

    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + "]";
    }

    public static void main(String[] args) {
        Circle c = new Circle(2.0, "blue");

        System.out.println(c.toString());
        System.out.println("Area = " + c.getArea());
    }
}
