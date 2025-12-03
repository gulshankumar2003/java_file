public class MarriageEligibility {
public static void main(String[] args) {
int age = 19;
char gender = 'F'; // 'M' for male, 'F' for female
if (gender == 'M') {
if (age >= 21)
System.out.println("Male, Age " + age + ": Eligible for Marriage");
else
System.out.println("Male, Age " + age + ": Not Eligible for Marriage");
} else if (gender == 'F') {
if (age >= 18)
System.out.println("Female, Age " + age + ": Eligible for Marriage");
else
System.out.println("Female, Age " + age + ": Not Eligible for Marriage");
} else {
System.out.println("Invalid Gender");
}
}
}