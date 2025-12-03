class Employee {
int empId;
double salary;
static String companyName = "TechCorp";
void setDetails() {
int id = 101; // local variable
double sal = 55000; // local variable
empId = id;
salary = sal;
System.out.println("Employee ID: " + empId + ", Salary: " + salary + ", Company: " + companyName);
}
public static void main(String[] args) {
Employee e = new Employee();
e.setDetails();
}
}