class Employee {
    private void display() {
        System.out.println("This is a private method in Employee.");
    }
}

class Manager extends Employee {
    public void show() {
        // display(); // This would cause a compile-time error because display() is private.
        System.out.println("Trying to call the private method from the superclass will fail.");
        System.out.println("Private methods are not inherited.");
    }
}

public class Q9 {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.show();
    }
}