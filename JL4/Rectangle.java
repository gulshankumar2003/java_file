class Rectangle {
double length;
double breadth;
static String shapeName = "Rectangle";
void calculateArea() {
double l = 10; 
double b = 5; 
length = l;
breadth = b;
double area = length * breadth; 
System.out.println("Shape: " + shapeName + ", Area: " + area);
}
public static void main(String[] args) {
Rectangle rect = new Rectangle();
rect.calculateArea();
}
}