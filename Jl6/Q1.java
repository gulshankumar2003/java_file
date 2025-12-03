class Animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Bark");
    }
}

public class Q1 {
    public static void main(String[] args) {
        Animal myDog = new Dog();
        myDog.sound();
    }
}