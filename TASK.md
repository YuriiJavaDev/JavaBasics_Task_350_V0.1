### You've been tasked with modeling a new generation of office equipment—a multi-tasking device.

#### - Define two separate capability protocols: Printable with a void print() command and Scannable with a void scan() command. Then, construct a MultiFunctionDevice class. This device should be a true multi-tasker, implementing both Printable and Scannable protocols.

#### - When the MultiFunctionDevice receives a print() command, it should display the message "Printing..." on the screen. Similarly, when it receives a scan() command, it should display "Scanning...".

```java
public class OfficeLauncherApp {
    public static void main(String[] args) {
        // A quick demo: the device can both print and scan
        MultiFunctionDevice device = new MultiFunctionDevice();
        device.print();
        device.scan();
    }
}
```
