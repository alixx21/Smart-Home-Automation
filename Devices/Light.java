package Devices;

import Bridge.DeviceController;
import java.util.Scanner;

public class Light implements Device {
    private boolean isOn = false;

    @Override
    public void turnon() {
        isOn = true;
        System.out.println("Light is now ON");
    }

    @Override
    public void turnoff() {
        isOn = false;
        System.out.println("Light is now OFF");
    }

    public void changeLamp() {
        System.out.println("Lamp bulb replaced successfully.");
    }

    public void sideLight() {
        System.out.println("Side light activated.");
    }

    public void blinkTest() {
        System.out.println("Running blink test...");
    }

    public void setTimer(int minutes) {
        System.out.println("Timer set for " + minutes + " minutes.");
    }

    public void showDeviceMenulight(Scanner sc, DeviceController controller) {
        while (true) {
            System.out.println("\nLIGHT MENU");
            System.out.println("1. Turn On");
            System.out.println("2. Turn Off");
            System.out.println("3. Back");
            System.out.print("Choose an action: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    controller.controlon();
                    lightOperations(sc);
                    break;
                case 2:
                    controller.controloff();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void lightOperations(Scanner sc) {
        while (true) {
            System.out.println("\nLIGHT OPERATIONS");
            System.out.println("1. Change Lamp");
            System.out.println("2. Side Light");
            System.out.println("3. Blink Test");
            System.out.println("4. Set Timer");
            System.out.println("5. Back");
            System.out.print("Choose operation: ");
            int op = sc.nextInt();

            switch (op) {
                case 1:
                    changeLamp();
                    break;
                case 2:
                    sideLight();
                    break;
                case 3:
                    blinkTest();
                    break;
                case 4:
                    System.out.print("Enter timer in minutes: ");
                    int minutes = sc.nextInt();
                    setTimer(minutes);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
