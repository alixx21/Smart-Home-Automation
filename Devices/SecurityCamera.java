package Devices;

import Bridge.DeviceController;
import java.util.Scanner;

public class SecurityCamera implements Device {
    private boolean isOn = false;
    private boolean isRecording = false;
    private boolean nightVision = false;

    @Override
    public void turnon() {
        isOn = true;
        System.out.println("Security Camera is now ON");
    }

    @Override
    public void turnoff() {
        isOn = false;
        isRecording = false;
        nightVision = false;
        System.out.println("Security Camera is now OFF");
    }

    public void nightVisionOn() {
        nightVision = true;
        System.out.println("Night vision activated.");
    }

    public void nightVisionOff() {
        nightVision = false;
        System.out.println("Night vision deactivated.");
    }

    public void startRecording() {
        if (!isOn) {
            System.out.println("Camera is OFF. Turn it on first.");
            return;
        }
        isRecording = true;
        System.out.println("Video recording started.");
    }

    public void stopRecording() {
        if (!isRecording) {
            System.out.println("Camera is not recording.");
            return;
        }
        isRecording = false;
        System.out.println("Video recording stopped.");
    }

    public void detectMotion() {
        if (!isOn) {
            System.out.println("Camera is OFF. Cannot detect motion.");
            return;
        }
        System.out.println("Motion detected! Alert sent to your phone.");
    }

    public void showDeviceMenucamera(Scanner sc, DeviceController controller) {
        while (true) {
            System.out.println("\nSECURITY CAMERA MENU");
            System.out.println("1. Turn On");
            System.out.println("2. Turn Off");
            System.out.println("3. Back");
            System.out.print("Choose an action: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    controller.controlon();
                    cameraOperations(sc);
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

    private void cameraOperations(Scanner sc) {
        while (true) {
            System.out.println("\nCAMERA OPERATIONS");
            System.out.println("1. Start Recording");
            System.out.println("2. Stop Recording");
            System.out.println("3. Turn On Night Vision");
            System.out.println("4. Turn Off Night Vision");
            System.out.println("5. Detect Motion");
            System.out.println("6. Back");
            System.out.print("Choose operation: ");
            int op = sc.nextInt();

            switch (op) {
                case 1:
                    startRecording();
                    break;
                case 2:
                    stopRecording();
                    break;
                case 3:
                    nightVisionOn();
                    break;
                case 4:
                    nightVisionOff();
                    break;
                case 5:
                    detectMotion();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
