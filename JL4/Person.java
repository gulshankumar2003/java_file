class Person {
String name;
int age;
static String country = "India";
void checkVotingEligibility() {
String n = "Ravi"; 
int a = 17; 
name = n;
age = a;
if (age >= 18) {

System.out.println(name + " from " + country + " is eligible to vote.");
} else {
System.out.println(name + " from " + country + " is NOT eligible to vote.");
}
}
public static void main(String[] args) {
Person p = new Person();
p.checkVotingEligibility();
}
}