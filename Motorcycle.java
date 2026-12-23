// Motorcycle is a subclass of Vehicle
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    // Constructor chaining: super(...) calls the Vehicle constructor
    public Motorcycle(String brand, String model, int year, boolean hasSidecar) {
        super(brand, model, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " " + model + ": motorcycle engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " " + model + ": motorcycle engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Motorcycle | Sidecar: " + (hasSidecar ? "yes" : "no"));
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
