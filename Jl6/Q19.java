class Animal {
    public void eat() {
        System.out.println("Animal is eating.");
    }
}

interface Flyable {
    void fly();
}

class Bird extends Animal implements Flyable {
    @Override
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

public class Q19 {
    public static void main(String[] args) {
        Bird bird = new Bird();
        bird.eat();
        bird.fly();
    }
}