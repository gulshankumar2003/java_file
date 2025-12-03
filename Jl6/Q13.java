class Animal {
    public void sound() {
        System.out.println("Animal sound");
    }
}

class Mammal extends Animal {
    @Override
    public void sound() {
        System.out.println("Growl");
    }
}

class Dog extends Mammal {
    @Override
    public void sound() {
        System.out.println("Bark");
    }
}

public class Q13 {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Mammal mammal = new Mammal();
        Dog dog = new Dog();

        animal.sound();
        mammal.sound();
        dog.sound();
    }
}