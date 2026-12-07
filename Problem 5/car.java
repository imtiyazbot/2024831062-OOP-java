class Car {

    String owner;
    String brand;
    int serialNumber;
    double fuel;
    boolean isRunning;

    Car(String owner, String brand, int serialNumber, double fuel) {
        this.owner = owner;
        this.brand = brand;
        this.serialNumber = serialNumber;
        this.fuel = fuel;
        this.isRunning = false;
    }

    void start() {
        if (fuel > 0) {
            isRunning = true;
            System.out.println("Car Started");
        } else {
            System.out.println("Not enough fuel");
        }
    }

    void stop() {
        isRunning = false;
        System.out.println("Car Stopped");
    }

    void checkFuel() {
        System.out.println("Fuel: " + fuel + " liters");
    }

    void displayInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Brand: " + brand);
        System.out.println("Serial Number: " + serialNumber);
        System.out.println("Fuel: " + fuel);
        System.out.println("Running: " + isRunning);
    }
}

public class car {
    public static void main(String[] args) {

        Car car1 = new Car("Emon", "Toyota", 101, 40);

        car1.displayInfo();

        car1.start();
        car1.checkFuel();

        car1.stop();
    }
}