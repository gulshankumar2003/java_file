class Palindrome {
static int countChecks = 0;
void checkPalindrome() {
int num = 121; // local variable
int original = num; // local variable
int rev = 0;
while (num > 0) {
int digit = num % 10;
rev = rev * 10 + digit;
num /= 10;
}
countChecks++;
if (original == rev) {
System.out.println(original + " is a Palindrome. Checks: " +countChecks);
} else {
System.out.println(original + " is NOT a Palindrome. Checks: " +countChecks);
}
}
public static void main(String[] args) {
Palindrome p = new Palindrome();
p.checkPalindrome();
}
}