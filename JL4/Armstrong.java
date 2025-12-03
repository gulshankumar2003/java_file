class Armstrong {
static int totalChecks = 0;
void checkArmstrong() {
int num = 153; // local variable
int original = num;
int sum = 0;
while (num > 0) {
int digit = num % 10;

sum += digit * digit * digit;
num /= 10;
}
totalChecks++;
if (original == sum) {
System.out.println(original + " is an Armstrong Number. Total Checks: " + totalChecks);
} else {
System.out.println(original + " is NOT an Armstrong Number. Total Checks: " + totalChecks);
}
}
public static void main(String[] args) {
Armstrong a = new Armstrong();
a.checkArmstrong();
}
}