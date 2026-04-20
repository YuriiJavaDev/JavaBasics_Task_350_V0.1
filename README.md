# Multi-Function Device: Multiple Interface Implementation (JavaBasics_Task_350_V0.1)

## 📖 Description
Modern office hardware often combines several distinct functionalities into a single physical unit. This project models such a **Multi-Function Device (MFD)** by leveraging Java's ability to implement multiple interfaces. By separating the `Printable` and `Scannable` capabilities into individual protocols, we adhere to the **Interface Segregation Principle**. The `MultiFunctionDevice` class then integrates these separate behaviors, proving that a single Java class can satisfy multiple behavioral contracts simultaneously.

## 📋 Requirements Compliance
- **Capability Separation**: Defined two distinct interfaces, `Printable` and `Scannable`, to isolate specific actions.
- **Multiple Implementation**: Engineered the `MultiFunctionDevice` to implement both protocols, granting it dual functionality.
- **Contract Fulfillment**: Provided concrete implementations for both `print()` and `scan()` methods with appropriate console feedback.
- **Architectural Flexibility**: Demonstrated how complex objects can be composed of simpler, reusable behavioral interfaces.

## 🚀 Architectural Stack
- Java 8+ (Multiple Interface Implementation, Polymorphism)

## 🏗️ Implementation Details
- **Printable**: Interface defining the printing capability.
- **Scannable**: Interface defining the scanning capability.
- **MultiFunctionDevice**: The concrete class representing the integrated hardware.
- **OfficeLauncherApp**: The entry point for testing the multi-tasking capabilities.

## 📋 Expected result
```text
Printing...
Scanning...
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_350/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── OfficeLauncherApp.java
    │                 └── office/
    │                     ├── capabilities/
    │                     │   ├── Printable.java
    │                     │   └── Scannable.java
    │                     └── devices/
    │                         └── MultiFunctionDevice.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.office.devices.MultiFunctionDevice;

public class OfficeLauncherApp {

    public static void main(String[] args) {

        MultiFunctionDevice device = new MultiFunctionDevice();

        device.print();
        device.scan();
    }
}
```
```java
package com.yurii.pavlenko.office.capabilities;

public interface Printable {
    void print();
}
```
```java
package com.yurii.pavlenko.office.capabilities;

public interface Scannable {
    void scan();
}
```
```java
package com.yurii.pavlenko.office.devices;

import com.yurii.pavlenko.office.capabilities.Printable;
import com.yurii.pavlenko.office.capabilities.Scannable;

public class MultiFunctionDevice implements Printable, Scannable {

    @Override
    public void print() {
        System.out.println("Printing...");
    }

    @Override
    public void scan() {
        System.out.println("Scanning...");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
