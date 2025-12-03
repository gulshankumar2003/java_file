public class ArmstrongCheck {
public static void main(String[] args) {
int num = 153; // 1^3 + 5^3 + 3^3 = 153
int original = num;
int sum = 0;
int d1 = num % 10;
num = num / 10;
int d2 = num % 10;
num = num / 10;
int d3 = num % 10;
sum = (d1 * d1 * d1) + (d2 * d2 * d2) + (d3 * d3 *
d3);

if (sum == original)
System.out.println(original + " is an Armstrong Number");
else
System.out.println(original + " is Not an Armstrong Number");
}
}