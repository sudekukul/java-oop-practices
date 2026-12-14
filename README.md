# Java OOP Practices

A collection of Object-Oriented Programming (OOP) exercises and university lab implementations written in Java. This repository demonstrates core OOP principles including encapsulation, static members, inheritance, method overriding/overloading, abstraction, interfaces, and polymorphism.

---

## Project Structure

### `ex1` — Classes, Static Members & `ArrayList`
* **`Product.java` & `testProduct.java`:** Models product items and applies conditional pricing updates (15% increase for items under 100.0 TL) using an `ArrayList`.
* **`Student.java` & `testStudent.java`:** Implements automatic ID generation via a `static` counter and filters passing students (average $\ge 60$) using a `private static` helper method.
* **`Library.java` & `testLibrary.java`:** Manages book borrowing and returning operations with case-insensitive title lookups (`borrowBookByTitle`) and live inventory updates.

### `ex2` — Inheritance, Overriding & Polymorphism
* **`Device.java`:** Base superclass defining shared attributes (`brand`, `model`, `price`), object equality (`equals`), price comparison (`comparePrice`), and standard discount calculation (`calculateDisPrice()`).
* **`Laptop.java`:** Subclass extending `Device` with `ramSize`, demonstrating constructor chaining (`super(...)`), method overriding (`toString()`), and method overloading (`calculateDisPrice(double extraDiscount)`).
* **`SmartPhone.java`:** Subclass extending `Device` with `cameraResolution` and customized discount pricing rules.
* **`TestDevice.java`:** Driver class generating a polymorphic `ArrayList<Device>` inventory, counting subclass instances via `instanceof`, and identifying the highest-priced device.

### `ex3` — Abstraction, Interfaces & Polymorphism
* **`Taxable.java`:** Interface defining the `calculateTax()` contract for taxable entities.
* **`Employee.java`:** Abstract superclass implementing `Taxable`, encapsulating shared employee fields (`name`, `id`, `baseSalary`), ID-based equality (`equals`), and declaring the abstract `calculateSalary()` method.
* **`FullTimeEmployee.java`:** Subclass extending `Employee` with a `bonus` attribute, calculating total salary (`baseSalary + bonus`) and a 20% tax rate.
* **`PartTimeEmployee.java`:** Subclass extending `Employee` with `hoursWorked` and `hourlyRate`, calculating hourly-based salary and a 10% tax rate.
* **`TestEmployee.java`:** Driver class verifying object equality, managing a polymorphic `ArrayList<Employee>` staff list, counting employee types with `instanceof`, and computing total tax paid.

---

## Technologies & Environment
* **Language:** Java (JDK)
* **IDE:** Apache NetBeans IDE
* **Version Control:** Git & GitHub
//github.com/sudekukul/java-oop-practices.git](https://github.com/sudekukul/java-oop-practices.git)

