package Devices;

import Bridge.DeviceController;
import java.util.Scanner;

public class TV implements Device {
    private boolean isOn = false;
    private int volume = 50;
    private int channelId = -1;

    private String[] channels = {
            "Qazaqstan",
            "Qazsport",
            "Balapan",
            "Cartoon Network",
            "Nickelodeon",
            "NTK",
            "Astana TV",
            "Abai TV"
    };

    @Override
    public void turnon() {
        isOn = true;
        System.out.println("TV is now ON");
        showChannelList();
        Scanner sc = new Scanner(System.in);
        System.out.print("Choose channel (1-" + channels.length + "): ");
        channelId = sc.nextInt() - 1;
        if (channelId >= 0 && channelId < channels.length) {
            System.out.println("Now playing: " + channels[channelId]);
        } else {
            System.out.println("Invalid channel number.");
        }
    }

    @Override
    public void turnoff() {
        isOn = false;
        System.out.println("TV is now OFF");
    }

    public void showChannelList() {
        System.out.println("\nAvailable Channels:");
        for (int i = 0; i < channels.length; i++) {
            System.out.println((i + 1) + ". " + channels[i]);
        }
    }

    public void changeChannel(int number) {
        if (!isOn) {
            System.out.println("TV is OFF. Turn it on first.");
            return;
        }
        if (number >= 1 && number <= channels.length) {
            channelId = number - 1;
            System.out.println("Channel changed to: " + channels[channelId]);
        } else {
            System.out.println("Invalid channel number.");
        }
    }

    public void volumeUpTV(int percent) {
        if (!isOn) {
            System.out.println("TV is OFF. Turn it on first.");
            return;
        }
        volume += percent;
        if (volume > 100) volume = 100;
        System.out.println("Volume increased to " + volume + "%");
    }

    public void volumeDownTV(int percent) {
        if (!isOn) {
            System.out.println("TV is OFF. Turn it on first.");
            return;
        }
        volume -= percent;
        if (volume < 0) volume = 0;
        System.out.println("Volume decreased to " + volume + "%");
    }

    public void showDeviceMenutv(Scanner sc, DeviceController controller) {
        while (true) {
            System.out.println("\nTV MENU");
            System.out.println("1. Turn On");
            System.out.println("2. Turn Off");
            System.out.println("3. Back");
            System.out.print("Choose an action: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    controller.controlon();
                    tvOperations(sc);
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

    private void tvOperations(Scanner sc) {
        while (true) {
            System.out.println("\nTV OPERATIONS");
            System.out.println("1. Change Channel");
            System.out.println("2. Show Channel List");
            System.out.println("3. Volume Up");
            System.out.println("4. Volume Down");
            System.out.println("5. Back");
            System.out.print("Choose operation: ");
            int op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.print("Enter channel number (1-" + channels.length + "): ");
                    int ch = sc.nextInt();
                    changeChannel(ch);
                    break;
                case 2:
                    showChannelList();
                    break;
                case 3:
                    System.out.print("Increase by (%): ");
                    int up = sc.nextInt();
                    volumeUpTV(up);
                    break;
                case 4:
                    System.out.print("Decrease by (%): ");
                    int down = sc.nextInt();
                    volumeDownTV(down);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
