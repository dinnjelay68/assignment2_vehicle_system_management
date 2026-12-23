// Truck is a subclass of Vehicle
public class Truck extends Vehicle {
    private double capacity; // in tons
    private int numAxles;

    // Constructor chaining: super(...) calls the Vehicle constructor
    public Truck(String brand, String model, int year, double capacity, int numAxles) {
        super(brand, model, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " " + model + ": truck engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " " + model + ": truck engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Truck | Capacity: " + capacity + " t | Axles: " + numAxles);
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
