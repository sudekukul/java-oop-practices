# Java OOP Practices

A collection of Object-Oriented Programming (OOP) exercises and university lab implementations written in Java using Apache NetBeans IDE. This repository demonstrates core OOP principles ranging from basic class design and `ArrayList` manipulation to inheritance, polymorphism, and runtime type checking.

---

## Repository Structure

### `ex1/` — Classes, Encapsulation, Static Members & `ArrayList`
Introductory OOP models focusing on object state management, static counters, and dynamic collections:
* **`Product.java` & `testProduct.java`:** Models product items and applies conditional pricing updates (increasing prices below 100.0 TL by 15%) across an `ArrayList`.
* **`Student.java` & `testStudent.java`:** Implements automatic ID generation using a `static` counter and filters passing students (average $\ge 60$) via a `static` helper method.
* **`Library.java` & `testLibrary.java`:** Simulates a book borrowing and returning system supporting case-insensitive title searches (`borrowBookByTitle`) and live inventory updates.

### `ex2/` — Inheritance, Polymorphism, Overriding & Overloading
A device management hierarchy practicing superclass-subclass relationships and polymorphic collections:
* **`Device.java`:** Base superclass defining `protected` attributes (`brand`, `price`, `features`), `toString()`, `equals(Device)`, `comparePrice(Device)`, and standard discount calculation (`calculateDisPrice()`).
* **`Laptop.java`:** Subclass extending `Device` with `ramSize`, demonstrating constructor chaining (`super(...)`), method overriding (`toString()`), and method overloading (`equals(Laptop)`).
* **`SmartPhone.java`:** Subclass extending `Device` with `cameraMP`, overriding `toString()` and overloading `calculateDisPrice(double extraDis)` for custom extra discounts.
* **`TestDevice.java`:** Driver class testing direct subclass method calls vs. polymorphic `ArrayList<Device>` storage, randomized object generation (`Math.random()`), `instanceof` type counting, and maximum price lookup.

---

## Core Concepts Covered
* **Encapsulation & Access Modifiers:** `private`, `protected`, `public`, getters/setters
* **Static Keyword:** Shared counters and utility methods
* **Inheritance:** `extends` keyword and `super` constructor/method calls
* **Polymorphism:** Storing subclass instances in `ArrayList<Device>` and dynamic method dispatch
* **Overriding vs. Overloading:** Customizing `toString()` vs. parameter-specific `equals()` and discount methods
* **Type Checking:** Identifying runtime object types with `instanceof`

---

## How to Run
1. Clone the repository:
   ```bash
   git clone [https://github.com/sudekukul/java-oop-practices.git](https://github.com/sudekukul/java-oop-practices.git)

