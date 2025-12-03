class Employee {
    String name = "John Doe";
}

class Manager extends Employee {
    Manager() {
        System.out.println("Manager's name is: " + super.name);
    }
}

public class Q6 {
    public static void main(String[] args) {
        new Manager();
    }
}