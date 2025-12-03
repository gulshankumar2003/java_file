class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class FullTimeEmployee extends Employee {
    FullTimeEmployee(int id, String name) {
        super(id, name);
    }

    void display() {
        System.out.println("Full-Time Employee ID: " + id + ", Name: " + name);
    }
}

class PartTimeEmployee extends Employee {
    PartTimeEmployee(int id, String name) {
        super(id, name);
    }

    void display() {
        System.out.println("Part-Time Employee ID: " + id + ", Name: " + name);
    }
}

public class Q16 {
    public static void main(String[] args) {
        FullTimeEmployee ft = new FullTimeEmployee(101, "Alice");
        PartTimeEmployee pt = new PartTimeEmployee(102, "Bob");

        ft.display();
        pt.display();
    }
}