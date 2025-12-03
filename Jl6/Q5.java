class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Manager extends Employee {
    Manager(int id, String name) {
        super(id, name);
    }

    void display() {
        System.out.println("Manager ID: " + id);
        System.out.println("Manager Name: " + name);
    }
}

public class Q5 {
    public static void main(String[] args) {
        Manager manager = new Manager(101, "Gulshan");
        manager.display();
    }
}