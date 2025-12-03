class Car {
String brand;
double mileage;
static int wheels = 4;
void display() {
String b = "Toyota"; 
double m = 18.5;
brand = b;
mileage = m;
System.out.println("Brand: " + brand + ", Mileage: " + mileage + " kmpl, Wheels: " + wheels);
}
public static void main(String[] args) {
Car c = new Car();
c.display();
}
}