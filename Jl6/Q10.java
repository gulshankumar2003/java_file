class Car {
    protected void startEngine() {
        System.out.println("Engine started.");
    }
}

class ElectricCar extends Car {
    public void run() {
        startEngine(); // Accessing the protected method
        System.out.println("Electric car is running.");
    }
}

public class Q10 {
    public static void main(String[] args) {
        ElectricCar myECar = new ElectricCar();
        myECar.run();
    }
}