# Vehicle Management System (Assignment 2)

A Java console application that demonstrates inheritance, abstraction, method overriding, and the relationship between vehicles and drivers.

## A. Project Overview

The system manages a small fleet of vehicles: a car, a motorcycle, and a truck. Each vehicle starts and stops its engine in its own way and prints its details. Drivers can be assigned to vehicles, and one driver can drive more than one vehicle.

OOP concepts used:
- **Abstraction:** `Vehicle` is an abstract class with abstract methods `startEngine()` and `stopEngine()`
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`
- **Method overriding:** every subclass overrides `startEngine()`, `stopEngine()`, and `displayInfo()`
- **Constructor chaining:** every subclass calls `super(brand, model, year)`
- **Composition / aggregation:** a `Vehicle` has a `Driver`, and one `Driver` can be shared by several vehicles
- **Array of objects:** `Vehicle[] fleet` stores different vehicle types

## B. Class Hierarchy

```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver  <-- used by Vehicle
```

### Vehicle (abstract superclass)
- Fields: `brand`, `model`, `year` (protected), `driver` (private)
- Constructor: `Vehicle(brand, model, year)`
- Abstract methods: `startEngine()`, `stopEngine()`
- Concrete methods: `displayInfo()` prints year, brand, model and the driver; `displayDriver()` prints "Driver: unassigned" when the driver is `null`
- `getAge(int currentYear)` has default access

### Subclasses
| Class | Extra fields |
|---|---|
| `Car` | `doors` (int), `fuelType` (String) |
| `Motorcycle` | `hasSidecar` (boolean) |
| `Truck` | `capacity` (double), `numAxles` (int) |

Each subclass constructor first calls `super(brand, model, year)`, so the common fields are set in `Vehicle`.

### Overridden methods
- `startEngine()` / `stopEngine()`: each vehicle prints its own message (car, motorcycle, truck engine)
- `displayInfo()`: calls `super.displayInfo()` for the common info, then adds the subclass fields

### Driver
- Fields: `name`, `licenseNumber` (private)
- Method: `displayDriverInfo()`
- **Composition:** every `Vehicle` has a `Driver` field
- **Aggregation:** drivers are created in `Main` and passed with `setDriver()`. Aruzhan drives both the car and the motorcycle, so one driver is linked to several vehicles and exists independently of them

### Access modifiers
- `private`: fields of the subclasses and `Driver`, and `driver` in `Vehicle`
- `protected`: `brand`, `model`, `year`, so subclasses can use them directly
- `public`: constructors and methods called from other classes
- default (no modifier): `getAge()`, visible only inside the same package

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

Or in IntelliJ IDEA: open the project and run `Main.java`.

## D. Screenshots

![Program output](docs/screenshots/run.png)

The output shows each vehicle starting and stopping its engine, the motorcycle without a driver ("Driver: unassigned"), the driver being reassigned, the driver list, and the age of each vehicle.

## E. Reflection

Inheritance made the design simpler because the common fields (brand, model, year) and the displayInfo method are written once in Vehicle, and every subclass reuses them. Making Vehicle abstract also means that each subclass is forced to implement startEngine and stopEngine.

Method overriding let each vehicle behave in its own way while the loop in Main stays the same: I call v.startEngine() for every vehicle and the right version runs. The most confusing part was the difference between protected and default access. Protected fields can be used in subclasses, while default access works only inside the same package, and at first I mixed them up.
