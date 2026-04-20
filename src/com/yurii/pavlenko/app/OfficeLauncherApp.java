package com.yurii.pavlenko.app;

import com.yurii.pavlenko.office.devices.MultiFunctionDevice;

/**
 * Demonstrates the functionality of the multi-tasking office device.
 */
public class OfficeLauncherApp {

    public static void main(String[] args) {
        // Create an instance of the multi-function device
        MultiFunctionDevice device = new MultiFunctionDevice();

        // Trigger both capabilities
        device.print();
        device.scan();
    }
}