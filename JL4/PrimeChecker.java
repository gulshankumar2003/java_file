class PrimeChecker {
static int totalPrimeChecks = 0;
void checkPrime() {
int num = 29; // local variable
boolean isPrime = true;
if (num <= 1) isPrime = false;
else {
for (int i = 2; i <= num / 2; i++) {
if (num % i == 0) {
isPrime = false;
break;
}
}
}
totalPrimeChecks++;
if (isPrime) {
System.out.println(num + " is Prime. Total Checks: " +totalPrimeChecks);
} else {
System.out.println(num + " is NOT Prime. Total Checks: " +totalPrimeChecks);
}
}

public static void main(String[] args) {
PrimeChecker pc = new PrimeChecker();
pc.checkPrime();
}
}