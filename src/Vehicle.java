// Abstract superclass for all vehicles in the fleet
public abstract class Vehicle {
    // protected: subclasses (Car, Motorcycle, Truck) can use these fields directly
    protected String brand;
    protected String model;
    protected int year;

    // private: the driver is accessed only through setDriver/getDriver
    private Driver driver;

    // Constructor: initializes the common fields of every vehicle
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Abstract methods: each subclass must give its own implementation
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method: prints the common vehicle info and the driver
    public void displayInfo() {
        System.out.println(year + " " + brand + " " + model);
        displayDriver();
    }

    // Prints the driver, or "unassigned" if there is no driver (null check)
    public void displayDriver() {
        if (driver == null) {
            System.out.println("Driver: unassigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    // Default (package-private) access: visible only inside the same package
    int getAge(int currentYear) {
        return currentYear - year;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public String getBrand() {
        return brand;
    }
}
