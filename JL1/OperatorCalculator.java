public class OperatorCalculator {
public static void main(String[] args) {
int a = 20, b = 10;
char op = '*';
if (op == '+')
System.out.println("Result: " + (a + b));
else if (op == '-')
System.out.println("Result: " + (a - b));
else if (op == '*')
System.out.println("Result: " + (a * b));
else if (op == '/')
System.out.println("Result: " + (a / b));
else
System.out.println("Invalid Operator");
}
}