package Devices;

import Bridge.DeviceController;
import java.util.Scanner;

public class Thermostat implements Device {
    private boolean isOn = false;
    private double temperature = 22.0;

    @Override
    public void turnon() {
        isOn = true;
        System.out.println("Thermostat is now ON");
    }

    public void check(){
        System.out.println("Cheking thermostat...");
        System.out.println("Temperature: 25 C" );
    }

    @Override
    public void turnoff() {
        isOn = false;
        System.out.println("Thermostat is now OFF");
    }

    public void setTemperature(double temp) {
        temperature = temp;
        System.out.println("Temperature set to " + temp + "°C");
    }



    public void showDeviceMenuthermo(Scanner sc, DeviceController controller) {
        while (true) {
            System.out.println("\nTHERMOSTAT MENU");
            System.out.println("1. Turn On");
            System.out.println("2. Turn Off");
            System.out.println("3. Back");
            System.out.print("Choose an action: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    controller.controlon();
                    thermostatOperations(sc);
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

    private void thermostatOperations(Scanner sc) {
        while (true) {
            System.out.println("\nTHERMOSTAT OPERATIONS");
            System.out.println("1. Check Temperature");
            System.out.println("2. Set Temperature");
            System.out.println("3. Show Current Temperature");
            System.out.println("4. Back");
            System.out.print("Choose option: ");
            int op = sc.nextInt();

            switch (op) {
                case 1:
                    check();
                    break;
                case 2:
                    System.out.print("Enter new temperature: ");
                    double temp = sc.nextDouble();
                    setTemperature(temp);
                    break;
                case 3:
                    System.out.println("Current temperature: " + temperature + "°C");
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
