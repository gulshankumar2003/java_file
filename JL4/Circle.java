class Circle {
double radius;
static double PI = 3.14;
void calculate() {
double r = 7;
radius = r;
double area = PI * r * r; 
double circumference = 2 * PI * r; 
System.out.println("Radius: " + radius + ", Area: " + area + ", Circumference: " + circumference);
}
public static void main(String[] args) {
Circle c = new Circle();
c.calculate();
}
}