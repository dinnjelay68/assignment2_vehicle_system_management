// Car is a subclass of Vehicle
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    // Constructor chaining: super(...) calls the Vehicle constructor
    public Car(String brand, String model, int year, int doors, String fuelType) {
        super(brand, model, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " " + model + ": car engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " " + model + ": car engine stopped");
    }

    // Uses the parent version first, then adds car details
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Car | Doors: " + doors + " | Fuel: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
