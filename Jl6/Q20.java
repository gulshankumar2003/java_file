class Vehicle {
    public void start() {
        System.out.println("Vehicle starts with a key.");
    }
}

interface RemoteControl {
    default void start() {
        System.out.println("Starts remotely.");
    }
}

class Car extends Vehicle implements RemoteControl {
    @Override
    public void start() {
        // Explicitly choose which start method to use
        super.start(); // To call Vehicle's start
        // RemoteControl.super.start(); // To call RemoteControl's start
        System.out.println("Car's own start implementation.");
    }
}

public class Q20 {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.start();
    }
}