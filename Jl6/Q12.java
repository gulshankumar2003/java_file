class Vehicle {
    String vehicleType;

    Vehicle(String vehicleType) {
        this.vehicleType = vehicleType;
        System.out.println("Vehicle constructor: " + vehicleType);
    }
}

class Car extends Vehicle {
    String carType;

    Car(String vehicleType, String carType) {
        super(vehicleType);
        this.carType = carType;
        System.out.println("Car constructor: " + carType);
    }
}

class ElectricCar extends Car {
    ElectricCar(String vehicleType, String carType) {
        super(vehicleType, carType);
        System.out.println("ElectricCar constructor.");
    }
}

public class Q12 {
    public static void main(String[] args) {
        new ElectricCar("4-wheeler", "Sedan");
    }
}