class Pen {
String color;
String type;
static String manufacturer = "Cello";
void display() {
String c = "Blue"; 
String t = "Gel"; 
color = c;
type = t;
System.out.println("Pen Color: " + color + ", Type: " + type + ", Manufacturer: " + manufacturer);
}
public static void main(String[] args) {
Pen p = new Pen();
p.display();
}
}