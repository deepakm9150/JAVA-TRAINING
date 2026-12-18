
class Vehicle {

    String brand;
    int speed;


    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }


    void start() {
        System.out.println(brand + " is starting...");
    }

    void displayInformation() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/hr");
    }
}

class Car extends Vehicle {

    int doors;

    Car(String brand, int speed, int doors) {
        super(brand, speed);
        this.doors = doors;
    }

    void displayInformation() {
        super.displayInformation();
        System.out.println("Number of Doors: " + doors);
    }
}

class Bike extends Vehicle {

    boolean hasGear;

    Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    void displayInformation() {
        super.displayInformation();
        System.out.println("Has Gear: " + hasGear);
    }
}

public class ClassInheritanceExample {

    public static void main(String[] args) {

        Car c1 = new Car("Hyundai", 180, 4);

        Bike b1 = new Bike("Yamaha", 120, true);

        System.out.println("----- CAR DETAILS -----");
        c1.start();
        c1.displayInformation();

        System.out.println("\n----- BIKE DETAILS -----");
        b1.start();
        b1.displayInformation();
    }
}
