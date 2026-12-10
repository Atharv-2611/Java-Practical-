abstract class Vehicle {
    private String make;
    private String model;
    private int year;

    Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public abstract String getVehicleType();

    public void displayDetails() {
        System.out.println("Vehicle Type: " + getVehicleType());
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

class Car extends Vehicle {
    private int numDoors;

    Car(String make, String model, int year, int numDoors) {
        super(make, model, year);
        this.numDoors = numDoors;
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Doors: " + numDoors);
    }
}

class Bike extends Vehicle {
    private boolean hasCarrier;

    Bike(String make, String model, int year, boolean hasCarrier) {
        super(make, model, year);
        this.hasCarrier = hasCarrier;
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Has Carrier: " + (hasCarrier ? "Yes" : "No"));
    }
}

class Truck extends Vehicle {
    private double loadCapacity;

    Truck(String make, String model, int year, double loadCapacity) {
        super(make, model, year);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public String getVehicleType() {
        return "Truck";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }
}

public class Exp06_VehicleManagementSystem {
    public static void main(String[] args) {
        // Dynamic method dispatch using superclass reference
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("Toyota", "Camry", 2020, 4);
        vehicles[1] = new Bike("Honda", "CBR", 2019, true);
        vehicles[2] = new Truck("Ford", "F-150", 2021, 2.5);

        System.out.println("=== Vehicle Management System ===");
        for (Vehicle vehicle : vehicles) {
            vehicle.displayDetails();
            System.out.println("--------------------------------");
        }
    }
}
