## The difference between interfaces and abstract classes.

### 1. Abstract Class: Let's Review the Basics

Before we move on to the comparison, let's refresh our memory on what an abstract class is.

An abstract class is a class that cannot be instantiated directly (you can't write new Animal() ), but can contain both regular (with implementation) and abstract (without implementation) methods. An abstract class is often used as a base for other classes that inherit its behavior and/or must implement certain methods.

For example, if our application has different modes of transportation, we could create an abstract class called Transport:

```java
public abstract class Transport {
    private String model;
    
    public Transport(String model) {
        this.model = model;
    }
    
    public String getModel() {
        return model;
    }
    
    // Abstract method - no implementation, only a declaration
    public abstract void move();
    
    // Regular method — implementation is
    public void printInfo() {
        System.out.println("Transport model: " + model);
    }
}
```

**Characteristics of an abstract class:**

- May contain fields (state).
- May contain implemented methods.
- May contain abstract methods (required to be implemented in descendants).
- Cannot be instantiated directly.
- Used for shared behavior and state.

### 2. Interface: Let's review the basics

**An interface** is a set of methods that a class must implement. An interface does not describe state (cannot have regular fields, only constants) and does not contain method implementations (before Java 8). An interface is a pure contract: "If you implement me, you must be able to do this."

Example of an interface:

```java
public interface Movable {
    void move(int x, int y);
}
```

**Interface Features:**

- Contains no state (only **public static final** constants).
- Before Java 8, only abstract methods (with Java 8, **default** and **static** methods were introduced, but more on them later).
- Methods are always **public abstract** by default.
- A class can implement multiple interfaces.
- Used to describe the capabilities, "what a class can do."

### 3. Comparison Table: Abstract Class vs. Interface

It's time to compare these two tools head-to-head! Here's a visual table:

| **Feature** | **Abstract Class** | **Interface** |
| --- | --- | --- |
| Syntax | `abstract class` | `interface` |
| Can it be instantiated? | No | No |
| Can it contain regular methods? | Yes | Before Java 8 — no, since Java 8 — only **default/static** |
| Can contain abstract methods? | Yes | Yes (all methods before Java 8 are abstract) |
| Can contain fields (state)? | Yes (any fields) | Only **public static final** (constants) |
| Can contain constructors? | Yes | No |
| Inheritance | Only one abstract/regular class | Can implement multiple interfaces |
| Method modifiers | Any (**public, protected, private**) | Default methods are **public abstract**. Since Java 9, you can add **private** methods for use within an interface |
| Inheritance via | `extends` | `implements` |
| Common uses | Common implementation and state | Description of capabilities and roles |
| JDK examples | `AbstractList, AbstractMap` | `Comparable, Runnable` |

### 4. When to use an interface and when an abstract class?

Use an **Interface** when:

- You want to describe "what a class can do" without worrying about how it does it.
- You need a class to implement multiple independent capabilities.
- Example: **Comparable** (can be compared), **Serializable** (can be serialized), **Runnable** (can be run in a thread).

Use an **Abstract Class** when:

- You want to define a common implementation and state that will be shared by all descendants.
- You need all descendants to have certain fields or methods with an implementation.
- Inheritance is strictly one-to-one: a class can inherit only one class (regular or abstract).

#### Real-Life Analogies

- An **interface** is like a "driver's license": if you have one, you *can* drive a car, but no one tells you what kind of car you can drive or how.
- An **abstract class** is like a "general blueprint of a car": all cars have a steering wheel, pedals, and an engine, but each brand implements the parts differently.

### 5. Examples from the Java Standard Library

**Interface: Comparable**

```java
public interface Comparable<T> {
    int compareTo(T o);
}
```

Any class that implements this interface must implement the **compareTo** method. For example, **String, Integer, LocalDate**, and many others.

**Abstract Class: AbstractList**

```java
public abstract class AbstractList<E> implements List<E> {
    // Default implementation of some List methods
    // Some methods are left abstract
}
```

**AbstractList** already implements some collection behavior (e.g., add/remove methods), but leaves some methods abstract so that inheritors can implement them differently.

### 6. Code Examples: Practical Comparison

#### Interface

Let's create an interface and a class that implements it.

```java
public interface Printable {
    void print();
}

public class Document implements Printable {
    @Override
    public void print() {
        System.out.println("Printing a document...");
    }
}
```

#### Abstract Class

Now the abstract class and its subclass.

```java
public abstract class Machine {
    public void turnOn() {
        System.out.println("The machine is turned on.");
    }
    
    public abstract void work();
}

public class Printer extends Machine {
    @Override
    public void work() {
        System.out.println("The printer is printing...");
    }
}
```

#### The class implements both: the interface and the abstract class.

```java
public class SmartPrinter extends Machine implements Printable {
    @Override
    public void work() {
        System.out.println("The smart printer is working...");
    }
    
    @Override
    public void print() {
        System.out.println("The smart printer is printing...");
    }
}
```

### 7. Multiple Interface Implementations: Why It's Cool

In Java, a class can inherit only one class (abstract or regular), but implement as many interfaces as it wants! This allows for flexible, extensible architectures.

```java
public interface Scannable {
    void scan();
}

public class MultiFunctionPrinter extends Machine implements Printable, Scannable {
    @Override
    public void work() {
        System.out.println("MFP is working...");
    }
    
    @Override
    public void print() {
        System.out.println("MFP is printing...");
    }
    
    @Override
    public void scan() {
        System.out.println("MFP is scanning...");
    }
}
```

#### When should you choose which?

- If you're designing basic functionality with shared state (e.g., fields), use an **abstract class**.
- If you want to attach "capability labels" to objects (e.g., "can print," "can be compared," "can be serialized"), use **interfaces**.
- If you're unsure, start with an interface. In Java, this is considered good form: interfaces provide greater flexibility and extensibility.

### 8. Common Mistakes and Pitfalls

**Mistake №1: Trying to inherit multiple classes – Java won't let you!**

A class can only inherit one class but implement multiple interfaces. For example, **class A extends B, C** is an error, but **class A extends B implements X, Y, Z** is fine.

**Mistake №2: Confusing interface and class fields.**

Only constants (public static final) can be declared in an interface. You can't declare regular state, such as private int count; – the compiler will stop you immediately.

**Mistake №3: Not implementing all interface methods.**

If a class doesn't implement at least one interface method, it must be declared as abstract, otherwise the compiler will throw an error.

**Mistake №4: Trying to create an instance of an interface or abstract class.**

Both of these types are "semi-finished" objects. They can only be extended, not instantiated directly:

```java
    Printable p = new Printable(); // Error!
    Machine m = new Machine(); // Error!
```

**Mistake №5: Thinking an interface can have a constructor.**

Interfaces cannot have constructors because they do not describe the state of objects. Only classes (regular and abstract) can.
