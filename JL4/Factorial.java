class Factorial {
static int totalCalls = 0;
void computeFactorial() {
int num = 5; // local variable
int fact = 1;
for (int i = 1; i <= num; i++) {
fact *= i;
}
totalCalls++;
System.out.println("Factorial of " + num + " is " + fact + " Total Calls: " + totalCalls);
}

public static void main(String[] args) {
Factorial f = new Factorial();
f.computeFactorial();
}
}