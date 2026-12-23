***A. Project Overview***
This project is a Java-based Vehicle Management System created to demonstrate core Object-Oriented Programming principles, including inheritance, abstraction, method overriding, composition, and aggregation.
• Abstraction: Implemented via the abstract superclass Vehicle, which defines common properties and abstract methods (startEngine and stopEngine) without providing their specific implementations.
• Inheritance: Car, Motorcycle, and Truck extend Vehicle, reusing common fields (brand, year, driver) and the concrete method displayInfo.
• Composition and Aggregation: Each Vehicle holds a reference to a Driver object. One Driver instance can be assigned to multiple vehicles simultaneously (aggregation).

***B. Class Hierarchy***
Superclass:
• Vehicle (abstract): Contains shared attributes (brand, year, driver), a constructor, a concrete method displayInfo, a null-safe method displayDriver, and two abstract methods: startEngine and stopEngine.
Subclasses:
• Car (extends Vehicle): Adds doors (int) and fuelType (String). Calls super(brand, year) in its constructor and overrides startEngine, stopEngine, and displayInfo.
• Motorcycle (extends Vehicle): Adds hasSidecar (boolean). Calls super(brand, year) in its constructor and overrides startEngine, stopEngine, and displayInfo.
• Truck (extends Vehicle): Adds capacity (double) and numAxles (int). Calls super(brand, year) in its constructor and overrides startEngine, stopEngine, and displayInfo.
Associated Class:
• Driver: Stores name and licenseNumber with a displayDriverInfo method.
Access Modifiers Used:
• protected: Used in Vehicle for brand, year, and driver so subclasses can access them directly while keeping them hidden from unrelated classes in other packages.
• private: Used in Car, Motorcycle, Truck, and Driver for class-specific fields to ensure encapsulation.
• public: Used for constructors, getters/setters, and methods that need to be called from Main.

***C. Instructions to Compile and Run***
Open a terminal in the project root directory and run:
cd src
javac *.java
java Main
***D. Screenshots***
![Program Output](docs/screenshots/output.png)


***E. Reflection***
Using inheritance significantly simplified the design by eliminating code duplication. Instead of declaring brand, year, and driver-related logic separately in Car, Motorcycle, and Truck, all common structure was centralized in the abstract Vehicle superclass. Storing all objects inside a single Vehicle array also made processing them in Main clean and scalable.
Method overriding allowed each subclass to customize engine startup, shutdown, and display behavior while maintaining a shared interface through the superclass. Working with protected and default (package-private) access modifiers required careful attention: protected made fields conveniently accessible inside subclasses, whereas keeping subclass-specific fields private preserved encapsulation and prevented accidental modification from other classes in the same package.