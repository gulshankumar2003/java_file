public class MarksCalculation {
public static void main(String[] args) {
int m1 = 45, m2 = 50, m3 = 35;
int total = m1 + m2 + m3;
float percentage = (total / 3.0f);
System.out.println("Total Marks: " + total);
System.out.println("Percentage: " + percentage);
if (m1 >= 40 && m2 >= 40 && m3 >= 40 && percentage >=
40)
System.out.println("Result: Pass");
else
System.out.println("Result: Fail");
}
}
