1. Project Overview
The Vehicle Management System is a Java project that demonstrates OOP principles: inheritance, abstraction, encapsulation, composition, and aggregation.
The program manages cars, motorcycles, and trucks. Each vehicle can start and stop its engine, display information, and have an assigned driver.
`Vehicle` is the abstract superclass. `Car`, `Motorcycle`, and `Truck` inherit from it. Composition is demonstrated through the Vehicle–Engine relationship, while aggregation is demonstrated through independently created Driver objects assigned to vehicles.

2. Class Hierarchy
- Vehicle: Abstract superclass containing common fields, `displayInfo()`, and abstract engine methods.
- Car: Adds doors and fuel type.
- Motorcycle: Adds the `hasSidecar` field.
- Truck:0Adds capacity and number of axles.
- Driver: Stores the driver's name and license number.
- Engine: Represents the engine owned by each vehicle.
Subclasses override `startEngine()` and `stopEngine()`. They also override `displayInfo()` to show specific information.
The project uses:
- `private` to protect fields.
- `protected` to allow subclass access.
- `public` to make methods accessible to other classes.

3. Screenshots


![Screenshot 1](docs/screenshots/Скриншот%202026-12-23%20181909.png)

![Screenshot 2](docs/screenshots/Скриншот%202026-12-23%20181926.png)


4.Reflection

This project helped me understand OOP principles in Java. Inheritance reduced code repetition, while method overriding allowed each vehicle to have its own behavior. Using a `Vehicle` array also helped me understand polymorphism.

One challenge was understanding access modifiers and constructor chaining with `super`. I also learned to check for null references to avoid runtime errors. Overall, this assignment improved my understanding of Java and OOP.
