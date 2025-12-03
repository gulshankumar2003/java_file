class Vehicle {
    public void start() {
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle {
    // Inherits start()
}

class ElectricCar extends Car {
    public void run() {
        super.start(); // Calling grandparent's method
        System.out.println("Electric car is running.");
    }
}

public class Q14 {
    public static void main(String[] args) {
        ElectricCar myECar = new ElectricCar();
        myECar.run();
    }
}