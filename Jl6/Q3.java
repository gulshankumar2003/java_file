class Shape {
    public double area() {
        return 0.0;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

public class Q3 {
    public static void main(String[] args) {
        Shape shape = new Shape();
        System.out.println("Area of Shape: " + shape.area());

        Circle circle = new Circle(5.0);
        System.out.println("Area of Circle: " + circle.area());
    }
}