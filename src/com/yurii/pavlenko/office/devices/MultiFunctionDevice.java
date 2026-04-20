package com.yurii.pavlenko.office.devices;

import com.yurii.pavlenko.office.capabilities.Printable;
import com.yurii.pavlenko.office.capabilities.Scannable;

/**
 * A multi-tasking office device that can both print and scan.
 * Demonstrates multiple interface implementation in Java.
 */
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