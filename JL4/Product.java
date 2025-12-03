class Product {
int id;
String name;
double price;
static double discountRate = 10; 
void calculateFinalPrice() {
int pid = 101;
String pname = "Laptop";
double p = 50000;
id = pid;
name = pname;
price = p;
double discount = (price * discountRate) / 100;
double finalPrice = price - discount;
System.out.println("Product: " + name + " Original Price: " + price  + discountRate + "% discount: " + finalPrice);
}

public static void main(String[] args) {
Product pr = new Product();
pr.calculateFinalPrice();
}
}