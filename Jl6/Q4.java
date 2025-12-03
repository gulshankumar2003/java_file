class Vehicle {
    public void move() {
        System.out.println("Vehicle is moving");
    }
}

class Car extends Vehicle {
    // Inherits the move() method
}

public class Q4 {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.move();
    }
}