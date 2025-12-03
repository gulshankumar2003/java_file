class SimpleInterest {
double principal, rate, time;
static String bank = "HDFC Bank";
void calculate() {
double p = 10000; 
double r = 5;
double t = 2;
principal = p;
rate = r;
time = t;
double si = (p * r * t) / 100;
System.out.println("Bank: " + bank + ", Simple Interest: " + si);
}
public static void main(String[] args) {
SimpleInterest s = new SimpleInterest();
s.calculate();
}
}