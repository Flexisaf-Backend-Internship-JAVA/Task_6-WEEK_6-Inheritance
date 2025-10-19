# Nested Class Demonstration in Java

This project demonstrates the use of **nested classes**, **access modifiers**, and **anonymous classes** in Java.

## 🧩 Concepts Demonstrated

### 1. Nested Classes
Java allows defining a class within another class. These are called **nested classes** and can be of two types:
- **Static Nested Class** – behaves like a normal top-level class but with access to static members of the outer class.
- **Inner (Non-static) Class** – has access to all members (including private ones) of the outer class.

### 2. Access Modifiers
Access modifiers control visibility:
- **public** – accessible from anywhere.
- **private** – accessible only within the same class.
- **protected** – accessible within the same package or subclasses.
- **default (no modifier)** – accessible within the same package.

In this program:
- `InnerPrivate` is a **private inner class** accessible only through an instance of the outer class.

### 3. Anonymous Classes
An **anonymous class** is a class without a name, declared and instantiated at the same time. It's commonly used to implement interfaces or extend classes in a single statement.

In this example, the interface `Greeting` is implemented anonymously within the method `demonstrateAnonymousClass()`.

### 4. How the Program Works
1. The `NestedClassDemo` class contains:
   - A private inner class `InnerPrivate`
   - A static nested class `StaticNested`
   - An interface `Greeting`
   - A method `demonstrateAnonymousClass()` implementing `Greeting` using an anonymous class.

2. The `main()` method:
   - Creates an instance of the outer class.
   - Accesses and runs methods from the private inner and static nested classes.
   - Demonstrates the use of an anonymous class.

### 5. Output
When you run the program, it displays:

```
This is a message from the private inner class.
This is a message from the static nested class.
Hello from the anonymous class!
```

### 💡 Key Takeaways
- Nested classes help group logically related classes together.
- Access modifiers define how these classes interact with each other.
- Anonymous classes simplify quick one-time class implementations.

---
**Author:** Ejiofor Joshua  
**Topic:** Nested Classes, Access Modifiers, and Anonymous Classes in Java
