class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    Student(String name) {
        super(name);
    }

    void displayName() {
        System.out.println("Student name: " + name);
    }
}

public class Q2 {
    public static void main(String[] args) {
        Student student = new Student("Gulshan");
        student.displayName();
    }
}