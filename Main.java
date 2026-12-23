public class Main {
    public static void main(String[] args) {
        // 1. Create drivers
        Driver aruzhan = new Driver("Aruzhan", "KZ-10492");
        Driver daniyar = new Driver("Daniyar", "KZ-88321");

        // 2. Create vehicles of different types
        Car car = new Car("Hyundai", "Sonata", 2021, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Kawasaki", "Ninja 400", 2020, false);
        Truck truck = new Truck("MAN", "TGX", 2017, 25.0, 3);

        // 3. Assign drivers (the motorcycle has no driver yet)
        car.setDriver(aruzhan);
        truck.setDriver(daniyar);

        // 4. Array of Vehicle objects
        Vehicle[] fleet = {car, motorcycle, truck};

        // 5. Loop: every vehicle uses its own overridden methods
        System.out.println("=== Fleet ===");
        for (Vehicle v : fleet) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println("---");
        }

        // Aggregation: the same driver (Aruzhan) is assigned to a second vehicle
        System.out.println("=== Reassigning driver ===");
        motorcycle.setDriver(aruzhan);
        motorcycle.displayInfo();

        // 6. Driver information for each vehicle
        System.out.println("=== Drivers ===");
        for (Vehicle v : fleet) {
            System.out.print(v.getBrand() + " -> ");
            v.displayDriver();
        }

        // Default access method (same package)
        System.out.println("=== Vehicle age in 2026 ===");
        for (Vehicle v : fleet) {
            System.out.println(v.getBrand() + ": " + v.getAge(2026) + " years");
        }
    }
}
