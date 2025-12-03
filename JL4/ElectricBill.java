class ElectricBill {
int units;
static double fixedCharge = 50.0;
void calculateBill() {
int u = 120; 
units = u;
double bill;
if (u <= 100) bill = u * 5;
else bill = (100 * 5) + (u - 100) * 7;
double total = bill + fixedCharge;
System.out.println("Units: " + units + ", Total Bill: " + total);
}
public static void main(String[] args) {
ElectricBill eb = new ElectricBill();
eb.calculateBill();
}
}
