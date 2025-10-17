package Devices;

import Bridge.DeviceController;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Clock implements Device {
    private boolean isOn = false;
    private LocalTime now;
    private int alarmAfterHours = 0;
    private int timerMinutes = 0;

    @Override
    public void turnon() {
        isOn = true;
        System.out.println("Clock is now ON");
        showCurrentTime();
    }

    @Override
    public void turnoff() {
        isOn = false;
        System.out.println("Clock is now OFF");
    }

    public void setAlarm(int hours) {
        alarmAfterHours = hours;
        System.out.println("Alarm will ring in " + hours + " hour(s).");
    }

    public void setTimer(int minutes) {
        timerMinutes = minutes;
        System.out.println("Timer set for " + minutes + " minutes.");
    }

    public void showCurrentTime() {
        now = LocalTime.now();
        System.out.println("Current time is: " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    }

    public void showDeviceMenuclock(Scanner sc, DeviceController controller) {
        while (true) {
            System.out.println("\nCLOCK MENU");
            System.out.println("1. Turn On");
            System.out.println("2. Turn Off");
            System.out.println("3. Back");
            System.out.print("Choose an action: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    controller.controlon();
                    clockOperations(sc);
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

    private void clockOperations(Scanner sc) {
        while (true) {
            System.out.println("\nCLOCK OPERATIONS");
            System.out.println("1. Show Current Time");
            System.out.println("2. Set Alarm (in hours)");
            System.out.println("3. Set Timer (in minutes)");
            System.out.println("4. Back");
            System.out.print("Choose operation: ");
            int op = sc.nextInt();

            switch (op) {
                case 1:
                    showCurrentTime();
                    break;
                case 2:
                    System.out.print("Enter number of hours until alarm: ");
                    int hours = sc.nextInt();
                    setAlarm(hours);
                    break;
                case 3:
                    System.out.print("Enter timer duration (minutes): ");
                    int minutes = sc.nextInt();
                    setTimer(minutes);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
