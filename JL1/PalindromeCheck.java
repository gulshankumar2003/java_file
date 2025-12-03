public class PalindromeCheck {
public static void main(String[] args) {
int num = 121;
int original = num;
int reversed = 0;
int d1 = num % 10;
num = num / 10;
int d2 = num % 10;
num = num / 10;
int d3 = num % 10;
reversed = (d1 * 100) + (d2 * 10) + d3;
if (original == reversed)
System.out.println(original + " is a Palindrome");
else
System.out.println(original + " is Not a Palindrome");
}
}