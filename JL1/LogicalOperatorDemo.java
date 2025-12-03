public class LogicalOperatorDemo {
public static void main(String[] args) {
boolean a = true, b = false;
char op = '&'; 
if (op == '&')
System.out.println("Result: " + (a && b));
else if (op == '|')
System.out.println("Result: " + (a || b));
else
System.out.println("Invalid Logical Operator");
}
}