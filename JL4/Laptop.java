class Laptop {
String brand;
int RAM;
static String os = "Windows";
void display() {
String b = "Dell"; 
int r = 16; 
brand = b;
RAM = r;
System.out.println("Laptop Brand: " + brand + ", RAM: " + RAM + "GB, OS: " + os);
}
public static void main(String[] args) {
Laptop l = new Laptop();
l.display();
}
}