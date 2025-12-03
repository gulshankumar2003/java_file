class Animal {
    public void eat() {
        System.out.println("Animal is eating");
    }
}

class Mammal extends Animal {
    // Inherits eat()
}

class Dog extends Mammal {
    public void demonstrate() {
        eat(); // Calling method from Animal
        System.out.println("Dog is eating");
    }
}

public class Q11 {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.demonstrate();
    }
}