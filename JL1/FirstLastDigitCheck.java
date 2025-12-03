public class FirstLastDigitCheck {
public static void main(String[] args) {
int num = 12341;
int lastDigit = num % 10;
int firstDigit = num / 10000;
if (firstDigit == lastDigit)
System.out.println(num + ": First and Last digits are the same");
else
System.out.println(num + ": First and Last digits are different");

}
}