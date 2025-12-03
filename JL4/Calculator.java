class Calculator {
static int operationsCount = 0;
void add() {
int a = 10; 
int b = 20;
int result = a + b;
operationsCount++;
System.out.println("Addition: " + result + ", Total Operations: " +operationsCount);
}
void subtract() {
int a = 30;

int b = 12;
int result = a - b;
operationsCount++;
System.out.println("Subtraction: " + result + ", Total Operations: " +
operationsCount);
}
void multiply() {
int a = 5;
int b = 6;
int result = a * b;
operationsCount++;
System.out.println("Multiplication: " + result + ", Total Operations: " + operationsCount);
}
void divide() {
int a = 40;
int b = 8;
int result = a / b;
operationsCount++;
System.out.println("Division: " + result + ", Total Operations: " +operationsCount);
}
public static void main(String[] args) {
Calculator c = new Calculator();
c.add();
c.subtract();
c.multiply();
c.divide();
}
}